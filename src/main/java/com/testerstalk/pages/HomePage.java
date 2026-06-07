package com.testerstalk.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Home Page Object Class
 * Author: Testers Talk
 */
public class HomePage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(HomePage.class);
    
    // Locators
    private static final By SEARCH_TEXTBOX = By.id("APjFqb");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    /**
     * Navigate to URL
     */
    public void goToURL(String url) {
        logger.info("Navigating to: " + url);
        navigateTo(url);
    }

    /**
     * Search with keywords
     */
    public void searchWithKeywords(String keyword) {
        logger.info("Searching for keyword: " + keyword);
        try {
            click(SEARCH_TEXTBOX);
            sendKeys(SEARCH_TEXTBOX, keyword);
            // Simulate pressing Enter
            driver.findElement(SEARCH_TEXTBOX).submit();
            logger.info("Search completed for keyword: " + keyword);
        } catch (Exception e) {
            logger.error("Failed to search with keyword: " + keyword, e);
            throw e;
        }
    }

    /**
     * Get search suggestions
     */
    public String getSearchFieldValue() {
        return getAttribute(SEARCH_TEXTBOX, "value");
    }
}
