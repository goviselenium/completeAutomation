package com.testerstalk.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Playlist Page Object Class
 * Author: Testers Talk
 */
public class PlaylistPage extends BasePage {
    
    private static final Logger logger = LogManager.getLogger(PlaylistPage.class);
    
    // Locators
    private static final By PLAYLIST_TITLE = By.cssSelector("h2.title");
    private static final By PLAYLIST_ITEMS = By.cssSelector("li[data-video-id]");

    public PlaylistPage(WebDriver driver) {
        super(driver);
    }

    /**
     * Get playlist title
     */
    public String getPlaylistTitle() {
        logger.info("Getting playlist title");
        return getText(PLAYLIST_TITLE);
    }

    /**
     * Get number of videos in playlist
     */
    public int getPlaylistVideoCount() {
        logger.info("Getting number of videos in playlist");
        try {
            return driver.findElements(PLAYLIST_ITEMS).size();
        } catch (Exception e) {
            logger.error("Failed to get playlist video count", e);
            return 0;
        }
    }

    /**
     * Click on specific video
     */
    public void clickVideoAtIndex(int index) {
        logger.info("Clicking on video at index: " + index);
        try {
            var videos = driver.findElements(PLAYLIST_ITEMS);
            if (index < videos.size()) {
                videos.get(index).click();
            } else {
                throw new IndexOutOfBoundsException("Video index out of bounds: " + index);
            }
        } catch (Exception e) {
            logger.error("Failed to click on video at index: " + index, e);
            throw e;
        }
    }
}
