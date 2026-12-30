import { test } from "./custom-fixture.js";
import { expect } from "@playwright/test";

test("We can pass in custom test fixtures", async ({ testUserData }) => {
    expect(testUserData.username).toEqual("billy123");
    expect(testUserData.password).toEqual("supersecur3");
});