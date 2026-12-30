import { test as base } from "@playwright/test";
import type { WikiFixtures } from "./interfaces.js";
import { WikiHomePOM } from "../pom/wikihome.js";

export const wikiTest = base.extend<WikiFixtures>({
    wikiHome: async ({ page }, use) => {
        const wikiHomePom = new WikiHomePOM(page);
        await use(wikiHomePom);
    }
});