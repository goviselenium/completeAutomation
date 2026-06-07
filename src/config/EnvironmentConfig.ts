import dotenv from 'dotenv';
import path from 'path';

export const SUPPORTED_ENVIRONMENTS = ['dev', 'uat', 'staging'] as const;
export type TestEnvironment = (typeof SUPPORTED_ENVIRONMENTS)[number];

export interface EnvironmentSettings {
    env: TestEnvironment;
    googleUrl: string;
    searchKeywords: string;
    dyn365: {
        username: string;
        password: string;
        orgUrl: string;
        cshAppId: string;
        cswAppId: string;
    };
    baseApiUrl: string;
    azureDevOps: {
        org: string;
        project: string;
        user: string;
        pass: string;
        testPlanId: string;
        testSuiteId: string;
        getApiUrl: string;
        patchApiUrl: string;
        updateTestPlan: boolean;
        pipeline: boolean;
    };
}

const projectRoot = path.resolve(__dirname, '../..');

function resolveAzureApiUrl(template: string, org: string, project: string): string {
    return template
        .replace(/\{Organization\}/g, org)
        .replace(/\{Project\}/g, project);
}

/**
 * Loads shared defaults from .env, then overrides with config/environments/<env>.env
 */
export function loadEnvironmentConfig(): TestEnvironment {
    const requestedEnv = (process.env.TEST_EXECUTION_ENV || 'dev').toLowerCase();

    if (!SUPPORTED_ENVIRONMENTS.includes(requestedEnv as TestEnvironment)) {
        throw new Error(
            `Unsupported TEST_EXECUTION_ENV "${requestedEnv}". Use one of: ${SUPPORTED_ENVIRONMENTS.join(', ')}`
        );
    }

    dotenv.config({ path: path.join(projectRoot, '.env') });
    dotenv.config({
        path: path.join(projectRoot, 'config', 'environments', `${requestedEnv}.env`),
        override: true,
    });

    process.env.TEST_EXECUTION_ENV = requestedEnv;
    return requestedEnv as TestEnvironment;
}

export function getEnvironmentConfig(): EnvironmentSettings {
    const env = (process.env.TEST_EXECUTION_ENV || 'dev').toLowerCase() as TestEnvironment;
    const org = process.env.AZURE_DEVOPS_ORG ?? '';
    const project = process.env.AZURE_DEVOPS_PROJECT ?? '';

    const getApiTemplate =
        process.env.TEST_PLAN_GET_API ??
        'https://dev.azure.com/{Organization}/{Project}/_apis/testplan/Plans/{0}/Suites/{1}/TestPoint?testCaseId={2}&api-version=7.2-preview.2';
    const patchApiTemplate =
        process.env.TEST_PLAN_PATCH_API ??
        'https://dev.azure.com/{Organization}/{Project}/_apis/test/Plans/{0}/Suites/{1}/points/{2}?api-version=7.2-preview.2';

    return {
        env,
        googleUrl: process.env.GOOGLE_URL ?? 'https://www.google.com/',
        searchKeywords: process.env.SEARCH_KEYWORDS ?? 'Playwright by Testers Talk',
        dyn365: {
            username: process.env.DYN365_USERNAME ?? '',
            password: process.env.DYN365_PASSWORD ?? '',
            orgUrl: process.env.DYN365_ORGURL ?? '',
            cshAppId: process.env.CSH_APPID ?? '',
            cswAppId: process.env.CSW_APPID ?? '',
        },
        baseApiUrl: process.env.BASE_API_URL ?? 'https://restful-booker.herokuapp.com',
        azureDevOps: {
            org,
            project,
            user: process.env.AZURE_DEVOPS_USER ?? '',
            pass: process.env.AZURE_DEVOPS_PASS ?? '',
            testPlanId: process.env.TEST_PLAN_ID ?? '',
            testSuiteId: process.env.TEST_SUITE_ID ?? '',
            getApiUrl: resolveAzureApiUrl(getApiTemplate, org, project),
            patchApiUrl: resolveAzureApiUrl(patchApiTemplate, org, project),
            updateTestPlan: process.env.UPDATE_TEST_PLAN === 'Yes',
            pipeline: process.env.PIPELINE === 'Yes',
        },
    };
}

export function shouldUpdateAzureDevOps(): boolean {
    const { azureDevOps } = getEnvironmentConfig();
    return azureDevOps.updateTestPlan && azureDevOps.pipeline;
}

export function getStorageStatePath(): string {
    const env = getEnvironmentConfig().env;
    return path.join(projectRoot, 'storage-state', `StorageState-${env}.json`);
}
