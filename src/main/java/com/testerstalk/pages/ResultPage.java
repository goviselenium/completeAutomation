package com.testerstalk.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Result Page Object Class
 * Author: Testers Talk
 */
public class ResultPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(ResultPage.class);
    
    // Locators
    private static final By RESULTS_CONTAINER = By.id("search");
    private static final By RESULT_ITEMS = By.cssSelector("div[data-sokoban-container]");

    public ResultPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Check if results are displayed
     */
    public boolean areResultsDisplayed() {
        logger.info("Checking if results are displayed");
        return isElementDisplayed(RESULTS_CONTAINER);
    }

    /**
     * Get number of results
     */
    public int getNumberOfResults() {
        logger.info("Getting number of results");
        try {
            return driver.findElements(RESULT_ITEMS).size();
        } catch (Exception e) {
            logger.error("Failed to get number of results", e);
            return 0;
        }
    }

    /**
     * Click on first result
     */
    public void clickFirstResult() {
        logger.info("Clicking on first result");
        try {
            By firstResultLink = By.cssSelector("a[href]");
            click(firstResultLink);
        } catch (Exception e) {
            logger.error("Failed to click on first result", e);
            throw e;
        }
    }
}
