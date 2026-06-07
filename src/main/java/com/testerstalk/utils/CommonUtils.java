package com.testerstalk.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.Iterator;

/**
 * Common utilities converted from Common.ts
 * Author: Testers Talk
 */
public class CommonUtils {

    private static final Logger logger = LogManager.getLogger(CommonUtils.class);
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static String stringFormat(String str, Object... args) {
        if (str == null || args == null || args.length == 0) {
            return str;
        }
        String result = str;
        for (int i = 0; i < args.length; i++) {
            result = result.replace("{" + i + "}", args[i] == null ? "" : args[i].toString());
        }
        return result;
    }

    public static void waitUntilAppIdle(WebDriver driver) {
        try {
            if (!(driver instanceof JavascriptExecutor)) {
                logger.warn("Driver does not support JavaScript execution");
                return;
            }
            JavascriptExecutor js = (JavascriptExecutor) driver;
            long start = System.currentTimeMillis();
            while (System.currentTimeMillis() - start < Duration.ofSeconds(30).toMillis()) {
                Object isIdle = js.executeScript("return (window.UCWorkBlockTracker && window.UCWorkBlockTracker.isAppIdle) ? window.UCWorkBlockTracker.isAppIdle() : undefined;");
                if (Boolean.TRUE.equals(isIdle)) {
                    logger.info("Application is idle.");
                    return;
                }
                Thread.sleep(500);
            }
            logger.warn("waitUntilAppIdle: timeout reached without app becoming idle");
        } catch (Exception e) {
            logger.error("waitUntilAppIdle failed, ignoring", e);
        }
    }

    public static void navigateToApps(WebDriver driver, String appId, String appName) {
        String url = String.format("/main.aspx?appid=%s", appId);
        logger.info("Navigate to " + appName + " - Start");
        driver.get(url);

        try {
            WebElement button = driver.findElement(By.xpath("//button[normalize-space()='" + appName + "']"));
            Assert.assertNotNull(button, "App button not found: " + appName);
            if (!button.isDisplayed()) {
                throw new AssertionError("App button is not visible: " + appName);
            }
            logger.info("Navigated to " + appName + " - Success");
        } catch (Exception e) {
            logger.error("Failed to navigate to app: " + appName, e);
            throw new RuntimeException(e);
        }
    }

    private static void readJsonReport() {
        String updatePlan = System.getenv("UPDATE_TEST_PLAN");
        String pipeline = System.getenv("PIPELINE");
        if (!"Yes".equalsIgnoreCase(updatePlan) || !"Yes".equalsIgnoreCase(pipeline)) {
            logger.info("Update test plan or pipeline conditions not met.");
            return;
        }

        String filePath = "json-test-report.json";
        waitForFile(filePath);

        try {
            JsonNode root = objectMapper.readTree(new File(filePath));
            AzureDevOpsHelper azureDevOps = new AzureDevOpsHelper();

            JsonNode suites = root.path("suites");
            if (!suites.isArray()) {
                logger.warn("json-test-report does not contain suites array");
                return;
            }

            for (JsonNode suite : suites) {
                JsonNode specs = suite.path("specs");
                if (!specs.isArray()) continue;

                for (JsonNode spec : specs) {
                    String testCaseTitle = spec.path("title").asText();
                    JsonNode tests = spec.path("tests");
                    if (!tests.isArray()) continue;

                    for (JsonNode test : tests) {
                        JsonNode results = test.path("results");
                        if (!results.isArray()) continue;

                        for (JsonNode result : results) {
                            String testCaseStatus = result.path("status").asText();
                            String numbersPart = null;
                            java.util.regex.Matcher matcher = java.util.regex.Pattern.compile("\\[(.*?)\\]").matcher(testCaseTitle);
                            if (matcher.find()) {
                                numbersPart = matcher.group(1);
                            }

                            if (numbersPart != null) {
                                for (String part : numbersPart.split(",")) {
                                    String id = part.trim();
                                    logger.info("Test Case & Status : " + id + " : " + testCaseStatus);
                                    azureDevOps.updateTestCaseStatus(id, testCaseStatus);
                                }
                            }
                        }
                    }
                }
            }

        } catch (Exception e) {
            logger.error("Error while reading JSON report", e);
        }
    }

    private static void waitForFile(String filePath) {
        try {
            Path path = Paths.get(filePath);
            while (!Files.exists(path)) {
                logger.info("Waiting for the file to be available: " + filePath);
                Thread.sleep(5000);
            }
            logger.info("File " + filePath + " is now available!");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            logger.error("Interrupted while waiting for file: " + filePath, e);
        }
    }

    public static void updateTestCaseStatusInTestPlan() {
        readJsonReport();
    }

    public static void loginToApplication(WebDriver driver) {
        driver.get("https://bakkappan.github.io/Testers-Talk-Practice-Site");
        Assert.assertTrue(driver.findElement(By.cssSelector("#siteHeader")).getText().contains("Testers Talk: A Practice Space for Passionate QA Minds"));

        driver.findElement(By.cssSelector("input[placeholder='Username']")).click();
        driver.findElement(By.cssSelector("input[placeholder='Username']")).sendKeys("TestersTalk");

        driver.findElement(By.cssSelector("input[placeholder='Password']")).click();
        driver.findElement(By.cssSelector("input[placeholder='Password']")).sendKeys("TestersTalk");

        driver.findElement(By.xpath("//button[text()='Login']")).click();

        Assert.assertTrue(driver.findElement(By.xpath("//*[contains(text(),'Welcome to Testers Talk!')]")).isDisplayed());
        Assert.assertTrue(driver.findElement(By.cssSelector("#welcomeMsg")).getText().contains("Welcome to Testers Talk!"));
    }

    public static void downloadAndValidateFileName(WebDriver driver, String btnText, String fileName) {
        throw new UnsupportedOperationException("downloadAndValidateFileName requires custom download setup, implement based on driver and file path.");
    }
}
