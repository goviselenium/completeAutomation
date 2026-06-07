// Import playwright module
import { test, expect } from '@playwright/test';

/**
 * Author Testers Talk
 */
test('Record at cursor test', async ({ page }) => {
    // Search on YouTube (avoids Google CAPTCHA during automation)
    await page.goto('https://www.youtube.com/results?search_query=playwright+by+testers+talk');

    // Click on playlist (name may vary slightly on YouTube)
    await page.getByRole('link', { name: /Playwright by Testers Talk/i }).first().click();

    // Validate web page title
    await expect(page).toHaveTitle(/Playwright by Testers Talk/i);
    
    await expect(page.getByRole('link', { name: 'Playwright Tutorial Full' })).toBeVisible();
    await expect(page.getByRole('link', { name: 'Playwright API Testing Tutorial Crash Course' })).toBeVisible();
    await expect(page.getByLabel('Playwright Tutorial Full Course 2024').locator('#video-title')).toContainText('Playwright Tutorial Full Course 2024 | Playwright Testing Tutorial');
    await expect(page.getByLabel('Playwright API Testing Tutorial Crash Course 2024').locator('#video-title')).toContainText('Playwright API Testing Tutorial Crash Course 2024');
});

