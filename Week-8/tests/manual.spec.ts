/*
    When creating test files, make sure that the ones that hold your test methods have ".spec" in the name
 */

import { test, expect } from "@playwright/test";

/*
    Playwright supports standard setup and teardown hooks. You access them through test. There is also a grouping tool called
    "describe" that allows you to group your tests and hooks that should only trigger for tests in the group.

    Keep in mind when running tests in parallel that each worker will run hook methods separately. This means that if you have a beforeAll that does some global setup, and you
    have 5 workers running your tests in parallel, that global setup will trigger 5 times. The best practice here is to not put your global setup in the beforeAll,
    instead use it for fixture setup.
 */

test.beforeAll("This is my one time setup", async () => {
    console.log("Our one time setup");
});

test.beforeEach("This is my each time setup", async ({ page }) => {
    // Note the page fixture. We don't do anything with it here, but it is the same fixture used in the test at the bottom of the file

    console.log("This runs before each test in the file");

    await page.goto("https://www.wikipedia.com");
});

test.afterEach("This is my after each time teardown", async () => {
    console.log("This runs after each test in the file");
});

test.afterAll("This is my one time teardown", async () => {
    console.log("This runs after all the tests");
});

test.describe("These tests any hooks are grouped", () => {
    test.beforeEach("This beforeEach is inside my describe() block", async () => {
        console.log("Console log from hook inside describe() block");
    });

    test("Here is my test in my describe() block", async () => {
        expect(5 + 5).toEqual(10);
    });
});

test("Here is my test outside of the describe() block", async () => {
    expect(10 - 5).toEqual(5);
});

/*
    Page is a fixture provided by Playwright. It is by far the most common fixture you will use since it provides the API for interacting with web pages.
    In a situation where you have a beforeEach hook, test, and afterEach hook, the same page fixture will be passed through each of those methods.
    This allows you to set up starting conditions, state, check values, anything really that needs to be tracked between hooks and test run.
 */
test("This test uses a built-in Playwright fixture", async ({ page }) => {
    // This is the same fixture as the one in the beforeEach hook above

    expect(page).not.toBeNull();

    await expect(page).toHaveTitle("Wikipedia");
});