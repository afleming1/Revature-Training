import type { WikiHomePOM } from "../pom/wikihome.js";

export interface WikiFixtures {
    wikiHome: WikiHomePOM
}

export interface SearchTestData {
    input: string,
    expectedTitle: string
}