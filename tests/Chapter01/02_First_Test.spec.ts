// Import playwright module
import { test, expect } from '@playwright/test';

/**
 * Author Testers Talk
 */
test('My First Playwright TypeScript Test', async ({ page }) => {
    // Search on YouTube (avoids Google CAPTCHA during automation)
    await page.goto('https://www.youtube.com/results?search_query=playwright+by+testers+talk');

    // Click on playlist (name may vary slightly on YouTube)
    const playlistLink = page.getByRole('link', { name: /Playwright by Testers Talk/i }).first();
    await playlistLink.click();

    // Validate web page title
    await expect(page).toHaveTitle(/Playwright by Testers Talk/i);
});