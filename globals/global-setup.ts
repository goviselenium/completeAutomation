import { chromium, FullConfig } from '@playwright/test';
import fs from 'fs';
import path from 'path';
import login from '../src/utils/Login';
import { getEnvironmentConfig, getStorageStatePath, loadEnvironmentConfig } from '../src/config/EnvironmentConfig';

/**
 * Author Testers Talk
 */
async function globalSetup(_config: FullConfig): Promise<void> {
  loadEnvironmentConfig();
  const { dyn365 } = getEnvironmentConfig();
  const authFile = getStorageStatePath();

  if (!dyn365.orgUrl) {
    console.log('DYN365_ORGURL is not set — skipping global login setup.');
    return;
  }

  fs.mkdirSync(path.dirname(authFile), { recursive: true });

  const browser = await chromium.launch({ headless: true });
  const page = await browser.newPage();
  await login(page, dyn365.orgUrl, dyn365.username, dyn365.password);
  await page.context().storageState({ path: authFile });
  await browser.close();

  console.log(`Saved authenticated storage state for ${getEnvironmentConfig().env}: ${authFile}`);
}

export default globalSetup;
