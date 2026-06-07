import { defineConfig, devices } from '@playwright/test';
import { getEnvironmentConfig, getStorageStatePath, loadEnvironmentConfig } from './src/config/EnvironmentConfig';

loadEnvironmentConfig();
const envConfig = getEnvironmentConfig();
const storageStatePath = getStorageStatePath();
const useDyn365Auth = Boolean(envConfig.dyn365.orgUrl);

/**
 * See https://playwright.dev/docs/test-configuration.
 */
export default defineConfig({
  testDir: './tests',
  testIgnore: ['**/ado_update.spec.ts'],

  timeout: 1 * 60 * 1000,
  expect: {
    timeout: 30000
  },
  fullyParallel: true,
  forbidOnly: !!process.env.CI,
  retries: process.env.CI ? 1 : 0,
  workers: process.env.CI ? 3 : 3,
  reporter: [
    ['html'],
    ['list'],
    ['json', { outputFile: 'json-test-report.json' }],
    ['junit', { outputFile: 'junit-test-report.xml' }],
    ['allure-playwright'],
  ],
  use: {
    baseURL: envConfig.dyn365.orgUrl || envConfig.googleUrl,
    testIdAttribute: 'data-tab-item',
    video: 'off',
    screenshot: 'on',
    headless: true,
    trace: 'on',
    actionTimeout: 45000,
    storageState: useDyn365Auth ? storageStatePath : undefined,
  },

  globalSetup: useDyn365Auth ? require.resolve('./globals/global-setup') : undefined,
  globalTeardown: require.resolve('./globals/global-teardown'),

  projects: [
    {
      name: `Google Chrome (${envConfig.env.toUpperCase()})`,
      use: {
        ...devices['Desktop Chrome'],
        channel: 'chrome',
        viewport: { width: 1440, height: 900 },
      }
    },
  ],
});
