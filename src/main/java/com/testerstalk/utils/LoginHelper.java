package com.testerstalk.utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * Login helper converted from Login.ts
 * Author: Testers Talk
 */
public class LoginHelper {

    private static final Logger logger = LogManager.getLogger(LoginHelper.class);
    private static final int TIMEOUT_SECONDS = 30;

    public static void login(WebDriver driver, String orgUrl, String username, String password) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_SECONDS));

        try {
            driver.get(orgUrl);
            logger.info("Navigated to " + orgUrl);

            By usernameField = By.cssSelector("input[placeholder='Email, phone, or Skype']");
            wait.until(ExpectedConditions.elementToBeClickable(usernameField));
            WebElement usernameElement = driver.findElement(usernameField);
            usernameElement.clear();
            usernameElement.sendKeys(username);

            By nextButton = By.xpath("//button[normalize-space()='Next']");
            wait.until(ExpectedConditions.elementToBeClickable(nextButton)).click();

            By passwordField = By.cssSelector("input[placeholder='Password']");
            wait.until(ExpectedConditions.elementToBeClickable(passwordField));
            WebElement passwordElement = driver.findElement(passwordField);
            passwordElement.clear();
            passwordElement.sendKeys(password);

            By signInButton = By.xpath("//button[normalize-space()='Sign in']");
            By yesButton = By.xpath("//button[normalize-space()='Yes']");

            wait.until(ExpectedConditions.elementToBeClickable(signInButton)).click();
            wait.until(ExpectedConditions.elementToBeClickable(yesButton)).click();

            // Optionally wait for navigation complete.
            wait.until(webDriver -> ((org.openqa.selenium.JavascriptExecutor) webDriver)
                    .executeScript("return document.readyState").equals("complete"));

            logger.info("Login process completed successfully");
        } catch (Exception e) {
            logger.error("Error during login", e);
            throw new RuntimeException(e);
        }
    }
}
