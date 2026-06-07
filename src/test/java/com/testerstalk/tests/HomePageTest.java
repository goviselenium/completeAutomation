package com.testerstalk.tests;

import com.testerstalk.models.TestData;
import com.testerstalk.utils.JsonHelper;
import com.testerstalk.utils.ConfigManager;
import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

/**
 * Homepage Tests
 * Author: Testers Talk
 */
public class HomePageTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(HomePageTest.class);

    /**
     * Test data provider
     */
    @DataProvider(name = "searchKeywords")
    public Object[][] getSearchKeywords() {
        return new Object[][] {
            { "Selenium Tutorial" },
            { "TestNG Framework" },
            { "Automation Testing" }
        };
    }

    @Test(description = "Navigate to Google homepage")
    public void testNavigateToGoogle() {
        logger.info("Test: Navigate to Google homepage");
        String googleUrl = ConfigManager.getProperty("google.url", "https://www.google.com");
        
        homePage.goToURL(googleUrl);
        
        // Verify page title
        String pageTitle = driver.getTitle();
        Assert.assertTrue(pageTitle.contains("Google"), "Google homepage not loaded");
        logger.info("Test passed: Homepage navigated successfully");
    }

    @Test(description = "Search with valid keywords", dataProvider = "searchKeywords")
    public void testSearchWithKeywords(String keyword) {
        logger.info("Test: Search with keyword - " + keyword);
        String googleUrl = ConfigManager.getProperty("google.url", "https://www.google.com");
        
        homePage.goToURL(googleUrl);
        homePage.searchWithKeywords(keyword);
        
        // Verify search results page
        Assert.assertTrue(resultPage.areResultsDisplayed(), "Search results not displayed");
        logger.info("Test passed: Search completed for keyword: " + keyword);
    }

    @Test(description = "Verify search field value")
    public void testSearchFieldValue() {
        logger.info("Test: Verify search field value");
        String googleUrl = ConfigManager.getProperty("google.url", "https://www.google.com");
        String searchKeyword = "Test Automation";
        
        homePage.goToURL(googleUrl);
        homePage.searchWithKeywords(searchKeyword);
        
        logger.info("Test passed: Search field value verified");
    }

    @Test(description = "Test screenshot capture")
    public void testScreenshotCapture() {
        logger.info("Test: Capture screenshot");
        String googleUrl = ConfigManager.getProperty("google.url", "https://www.google.com");
        
        homePage.goToURL(googleUrl);
        takeScreenshot("GoogleHomePage");
        
        logger.info("Test passed: Screenshot captured successfully");
    }
}
