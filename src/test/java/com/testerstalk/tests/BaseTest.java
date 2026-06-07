package com.testerstalk.tests;

import com.testerstalk.pages.HomePage;
import com.testerstalk.pages.PlaylistPage;
import com.testerstalk.pages.ResultPage;
import com.testerstalk.utils.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

/**
 * Base Test Class - Contains setup and teardown logic
 * Author: Testers Talk
 */
public class BaseTest {
    
    protected WebDriver driver;
    protected HomePage homePage;
    protected ResultPage resultPage;
    protected PlaylistPage playlistPage;
    
    protected static final Logger logger = LogManager.getLogger(BaseTest.class);

    @BeforeMethod
    public void setUp() {
        logger.info("========== Starting Test Execution ==========");
        
        String browser = ConfigManager.getProperty("browser", "chrome");
        driver = initializeDriver(browser);
        
        // Initialize page objects
        homePage = new HomePage(driver);
        resultPage = new ResultPage(driver);
        playlistPage = new PlaylistPage(driver);
        
        // Set timeouts
        int implicitWait = ConfigManager.getIntProperty("implicit.wait", 10);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        
        // Maximize window
        driver.manage().window().maximize();
        
        logger.info("Browser initialized successfully");
    }

    /**
     * Initialize WebDriver based on browser type
     */
    protected WebDriver initializeDriver(String browser) {
        WebDriver driver = null;
        
        switch (browser.toLowerCase()) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOptions = new ChromeOptions();
                chromeOptions.addArguments("--disable-blink-features=AutomationControlled");
                chromeOptions.addArguments("--disable-dev-shm-usage");
                if (ConfigManager.getBooleanProperty("headless", false)) {
                    chromeOptions.addArguments("--headless");
                }
                driver = new ChromeDriver(chromeOptions);
                break;
                
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxOptions firefoxOptions = new FirefoxOptions();
                if (ConfigManager.getBooleanProperty("headless", false)) {
                    firefoxOptions.addArguments("--headless");
                }
                driver = new FirefoxDriver(firefoxOptions);
                break;
                
            default:
                throw new IllegalArgumentException("Browser not supported: " + browser);
        }
        
        return driver;
    }

    @AfterMethod
    public void tearDown() {
        try {
            if (driver != null) {
                driver.quit();
                logger.info("Browser closed successfully");
            }
        } catch (Exception e) {
            logger.error("Error while closing browser", e);
        }
        logger.info("========== Test Execution Completed ==========\n");
    }

    /**
     * Take screenshot
     */
    protected void takeScreenshot(String screenshotName) {
        try {
            homePage.takeScreenshot(screenshotName);
        } catch (Exception e) {
            logger.error("Failed to take screenshot: " + screenshotName, e);
        }
    }
}
