package com.testerstalk.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import java.time.Duration;

/**
 * Base Page class for all page objects
 * Author: Testers Talk
 */
public class BasePage {
    
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected static final Logger logger = LogManager.getLogger(BasePage.class);
    private static final int TIMEOUT_SECONDS = 30;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(TIMEOUT_SECONDS));
    }

    /**
     * Navigate to URL
     */
    protected void navigateTo(String url) {
        try {
            driver.navigate().to(url);
            logger.info("Navigated to: " + url);
        } catch (Exception e) {
            logger.error("Failed to navigate to: " + url, e);
            throw e;
        }
    }

    /**
     * Wait for element to be visible
     */
    protected WebElement waitForElementVisible(By locator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        } catch (Exception e) {
            logger.error("Element not visible: " + locator, e);
            throw e;
        }
    }

    /**
     * Wait for element to be clickable
     */
    protected WebElement waitForElementClickable(By locator) {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(locator));
        } catch (Exception e) {
            logger.error("Element not clickable: " + locator, e);
            throw e;
        }
    }

    /**
     * Click on element
     */
    protected void click(By locator) {
        try {
            WebElement element = waitForElementClickable(locator);
            element.click();
            logger.info("Clicked on element: " + locator);
        } catch (Exception e) {
            logger.error("Failed to click on element: " + locator, e);
            throw e;
        }
    }

    /**
     * Send keys to element
     */
    protected void sendKeys(By locator, String text) {
        try {
            WebElement element = waitForElementVisible(locator);
            element.clear();
            element.sendKeys(text);
            logger.info("Sent keys to element: " + locator + " with text: " + text);
        } catch (Exception e) {
            logger.error("Failed to send keys to element: " + locator, e);
            throw e;
        }
    }

    /**
     * Get text from element
     */
    protected String getText(By locator) {
        try {
            WebElement element = waitForElementVisible(locator);
            return element.getText();
        } catch (Exception e) {
            logger.error("Failed to get text from element: " + locator, e);
            throw e;
        }
    }

    /**
     * Get attribute value
     */
    protected String getAttribute(By locator, String attributeName) {
        try {
            WebElement element = waitForElementVisible(locator);
            return element.getAttribute(attributeName);
        } catch (Exception e) {
            logger.error("Failed to get attribute: " + attributeName + " from element: " + locator, e);
            throw e;
        }
    }

    /**
     * Check if element is displayed
     */
    protected boolean isElementDisplayed(By locator) {
        try {
            return waitForElementVisible(locator).isDisplayed();
        } catch (Exception e) {
            logger.warn("Element not displayed: " + locator);
            return false;
        }
    }

    /**
     * Take screenshot
     */
    protected void takeScreenshot(String fileName) {
        try {
            java.io.File screenshot = ((org.openqa.selenium.TakesScreenshot) driver)
                    .getScreenshotAs(org.openqa.selenium.OutputType.FILE);
            java.nio.file.Path targetPath = java.nio.file.Paths.get("screenshots", fileName);
            java.nio.file.Files.createDirectories(targetPath.getParent());
            java.nio.file.Files.copy(screenshot.toPath(), targetPath, java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            logger.info("Screenshot saved: " + targetPath.toAbsolutePath());
        } catch (Exception e) {
            logger.error("Failed to take screenshot: " + fileName, e);
        }
    }
}
