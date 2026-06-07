import { updateTestCaseStatusInTestPlan } from '../src/utils/Common';
import { getEnvironmentConfig, loadEnvironmentConfig } from '../src/config/EnvironmentConfig';

/**
 * Author Testers Talk
 */
async function globalTeardown(): Promise<void> {
  loadEnvironmentConfig();
  const { env, azureDevOps } = getEnvironmentConfig();

  console.log(`Global teardown running for ${env.toUpperCase()} environment...`);

  if (azureDevOps.updateTestPlan && azureDevOps.pipeline) {
    await updateTestCaseStatusInTestPlan();
  } else {
    console.log('Azure DevOps test plan update skipped (UPDATE_TEST_PLAN or PIPELINE is not Yes).');
  }
}

export default globalTeardown;
