import { expect } from '@playwright/test';
import axios from 'axios';
import { getEnvironmentConfig } from '../config/EnvironmentConfig';

/**
 * Testers Talk
 */
class AzureDevOps {
    private getCredentials(): string {
        const { user, pass } = getEnvironmentConfig().azureDevOps;
        return Buffer.from(`${user}:${pass}`).toString('base64');
    }

    /**
     * Testers Talk
     */
    async updateTestCaseStatus(testCaseId: string, testCaseStatus: string): Promise<void> {
        try {
            const { testPlanId, testSuiteId } = getEnvironmentConfig().azureDevOps;
            const testPointId = await this.getTestPoint(testPlanId, testSuiteId, testCaseId);
            const outcome = testCaseStatus.charAt(0).toUpperCase() + testCaseStatus.slice(1);
            await this.updateTestPointStatus(testPlanId, testSuiteId, testPointId, outcome);

            console.log(`Updated Test Case ID ${testCaseId} as ${outcome} in Azure DevOps test plan`);
        } catch (error) {
            console.error('Error in updating test case status:', error);
        }
    }

    /**
     * Testers Talk
     */
    async getTestPoint(testPlanId: string, testSuiteId: string, testCaseId: string): Promise<string> {
        const { getApiUrl } = getEnvironmentConfig().azureDevOps;
        const values = [testPlanId, testSuiteId, testCaseId];
        const url = getApiUrl.replace(/{(\d+)}/g, (_match, number) => values[number] || _match);

        const getTestPointResponse = await axios.get(url, {
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Basic ${this.getCredentials()}`,
            },
        });

        const jsonResponse = getTestPointResponse.data;
        expect(getTestPointResponse.status).toBe(200);
        return jsonResponse.value[0].id;
    }

    /**
     * Testers Talk
     */
    async updateTestPointStatus(
        testPlanId: string,
        testSuiteId: string,
        testPointId: string,
        testCaseStatus: string
    ): Promise<void> {
        const { patchApiUrl } = getEnvironmentConfig().azureDevOps;
        const values = [testPlanId, testSuiteId, testPointId];
        const url = patchApiUrl.replace(/{(\d+)}/g, (_match, number) => values[number] || _match);

        const requestBody = {
            outcome: testCaseStatus,
        };

        const patchAPIResponse = await axios.patch(url, requestBody, {
            headers: {
                'Content-Type': 'application/json',
                Authorization: `Basic ${this.getCredentials()}`,
            },
        });
        expect(patchAPIResponse.status).toBe(200);
    }
}

export default AzureDevOps;
