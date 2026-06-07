import path from 'path';
import { pathToFileURL } from 'url';
import { test } from '@playwright/test';

/**
 * Author Testers Talk
 */
test('Count total tests in playwright report', async ({ page }) => {
    const reportPath = pathToFileURL(
        path.resolve(__dirname, '../playwright-report/index.html')
    ).href;

    await page.goto(reportPath);

    const testStatusCounts: Record<string, { total: number, passed: number, failed: number, flaky: number, skipped: number }> = {};

    const chips = await page.locator('.chip').all();

    for (const chip of chips) {
        const filePath = await chip.locator('.chip-header span').textContent();

        if (filePath) {
            let totalCount = 0;
            let passedCount = 0;
            let failedCount = 0;
            let flakyCount = 0;
            let skippedCount = 0;

            const testEntries = await chip.locator('.test-file-test').all();

            for (const testEntry of testEntries) {
                totalCount++;

                const testStatusIcon = await testEntry.locator('.test-file-test-status-icon svg').getAttribute('class');

                if (testStatusIcon?.includes('color-icon-success')) {
                    passedCount++;
                } else if (testStatusIcon?.includes('color-text-danger')) {
                    failedCount++;
                } else if (testStatusIcon?.includes('octicon')) {
                    skippedCount++;
                } else if (testStatusIcon?.includes('color-icon-warning')) {
                    flakyCount++;
                }
            }

            testStatusCounts[filePath] = {
                total: totalCount,
                passed: passedCount,
                failed: failedCount,
                flaky: flakyCount,
                skipped: skippedCount
            };
        }
    }

    console.log(testStatusCounts);
});
