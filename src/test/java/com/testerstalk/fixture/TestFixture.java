package com.testerstalk.fixture;

import com.testerstalk.pages.HomePage;
import com.testerstalk.pages.PlaylistPage;
import com.testerstalk.pages.ResultPage;
import com.testerstalk.tests.BaseTest;
import com.testerstalk.utils.JsonHelper;
import com.testerstalk.models.Module1TestDataContainer;
import com.testerstalk.models.Module1TestData;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

/**
 * Test fixture class for shared setup and teardown.
 */
public class TestFixture extends BaseTest {

    private static final Logger logger = LogManager.getLogger(TestFixture.class);

    protected Module1TestData module1TestData;

    @BeforeMethod(alwaysRun = true)
    public void beforeEach() {
        logger.info("Global before is running...");

        // Load test data if needed
        try {
            Module1TestDataContainer dataContainer = JsonHelper.loadJsonAsObject("src/test/resources/testdata/Module1TestData.json", Module1TestDataContainer.class);
            this.module1TestData = dataContainer.getModule1TestData();
            logger.info("Loaded module1 test data: " + this.module1TestData);
        } catch (Exception e) {
            logger.warn("Test data file not found or invalid, continuing without module1 data", e);
        }
    }

    @AfterMethod(alwaysRun = true)
    public void afterEach() {
        logger.info("Global afterEach is running...");
    }
}
