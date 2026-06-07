import { Locator, Page } from '@playwright/test';
import { getEnvironmentConfig } from '../config/EnvironmentConfig';

export class HomePage {
    readonly page: Page;
    readonly searchTextbox: Locator;

    constructor(page: Page) {
        this.page = page;
        this.searchTextbox = page.locator('#APjFqb');
    }

    async goToURL() {
        const { env, googleUrl } = getEnvironmentConfig();
        await this.page.goto(googleUrl);
        console.log(`Tests are running in ${env.toUpperCase()} environment.`);
    }

    async searchWithKeywords(keyword: string) {
        await this.searchTextbox.click();
        await this.searchTextbox.fill(keyword);
        await this.searchTextbox.press('Enter');
    }
}
