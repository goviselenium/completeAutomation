import { loadEnvironmentConfig } from '../config/EnvironmentConfig';
import { updateTestCaseStatusInTestPlan } from '../../src/utils/Common';

loadEnvironmentConfig();

async function run() {
  try {
    await updateTestCaseStatusInTestPlan();
  } catch (error) {
    console.error('Error executing updateTestCaseStatusInTestPlan:', error);
  }
}

run();
