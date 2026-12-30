import { test as base } from "@playwright/test";

// In TypeScript, interfaces are used to describe the shape of objects
export interface UserData {
    username: String,
    password: String
}

// Extend below requires an object shape as its generic, so we define one here
export interface FixtureShape {
    testUserData: UserData
}

/*
    To make Playwright auto provide your own custom fixtures, you extend the test function. A helpful way to distinguish the Playwright base test vs. your
    extended version of the test is to provide the base version with an alias. When you import a resource in TS, you can provide an alias for it.
 */
export const test = base.extend<FixtureShape>({
    // To get access to the use() function, which exposes our custom fixture to our tests, you first pass an empty object to the async callback
    // (or reference the built-in fixture you need), then pass in "use"
    testUserData: async ({}, use) => {
        // Once you have the shape of your custom fixture set up, you create the data

        const userData: UserData = {
            username: "billy123",
            password: "supersecur3"
        };

        // Once your data is ready, you provide it to the test by passing it into the use function
        await use(userData);
    }
});