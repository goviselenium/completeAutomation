package com.testerstalk.tests;

import org.testng.annotations.Test;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import com.testerstalk.utils.ConfigManager;

/**
 * Search Results Tests
 * Author: Testers Talk
 */
public class SearchResultsTest extends BaseTest {
    
    private static final Logger logger = LogManager.getLogger(SearchResultsTest.class);

    @Test(description = "Verify search results are displayed", groups = {"SmokeTesting"})
    public void testSearchResultsDisplayed() {
        logger.info("Test: Verify search results are displayed");
        String googleUrl = ConfigManager.getProperty("google.url", "https://www.google.com");
        
        homePage.goToURL(googleUrl);
        homePage.searchWithKeywords("Selenium");
        
        Assert.assertTrue(resultPage.areResultsDisplayed(), "Search results are not displayed");
        logger.info("Test passed: Search results are displayed");
    }

    @Test(description = "Verify number of results", groups = {"RegressionTesting"})
    public void testNumberOfSearchResults() {
        logger.info("Test: Verify number of search results");
        String googleUrl = ConfigManager.getProperty("google.url", "https://www.google.com");
        
        homePage.goToURL(googleUrl);
        homePage.searchWithKeywords("Java");
        
        int resultCount = resultPage.getNumberOfResults();
        Assert.assertTrue(resultCount > 0, "No search results found");
        logger.info("Search results count: " + resultCount);
        logger.info("Test passed: Results count verified");
    }

    @Test(description = "Click on first search result", groups = {"RegressionTesting"})
    public void testClickFirstResult() {
        logger.info("Test: Click on first search result");
        String googleUrl = ConfigManager.getProperty("google.url", "https://www.google.com");
        
        homePage.goToURL(googleUrl);
        homePage.searchWithKeywords("TestNG");
        resultPage.clickFirstResult();
        
        // Get the current URL to verify navigation
        String currentUrl = driver.getCurrentUrl();
        Assert.assertNotNull(currentUrl, "URL is null after clicking result");
        logger.info("Navigated to: " + currentUrl);
        logger.info("Test passed: First result clicked successfully");
    }
}
