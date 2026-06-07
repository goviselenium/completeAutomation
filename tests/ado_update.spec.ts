import { test } from '@playwright/test';
import { loadEnvironmentConfig } from '../src/config/EnvironmentConfig';
import { updateTestCaseStatusInTestPlan } from '../src/utils/Common';

/**
 * Manual Azure DevOps sync — reads json-test-report.json and updates test plan.
 * Run: npm run test:update-ado
 */
test('Sync Playwright results to Azure DevOps test plan', async () => {
    loadEnvironmentConfig();
    await updateTestCaseStatusInTestPlan();
});
