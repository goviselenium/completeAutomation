import fs from 'fs';
import path from 'path';
import { TestData } from '../interface/Module1TestData.interface';
import { getEnvironmentConfig } from '../config/EnvironmentConfig';

/**
 * author Testers Talk
 */
export async function loadTestData(): Promise<TestData> {
    const environment = getEnvironmentConfig().env;
    const directoryPath = path.join(__dirname, `../../test-data/`, environment);

    if (!fs.existsSync(directoryPath)) {
        throw new Error(
            `Test data folder not found for environment "${environment}": ${directoryPath}`
        );
    }

    const jsonData: TestData = {};
    fs.readdirSync(directoryPath).forEach((file) => {
        if (path.extname(file) === '.json') {
            const filePath = path.join(directoryPath, file);
            const fileContent: TestData = JSON.parse(fs.readFileSync(filePath, 'utf-8'));
            Object.assign(jsonData, fileContent);
        }
    });
    return jsonData;
}
