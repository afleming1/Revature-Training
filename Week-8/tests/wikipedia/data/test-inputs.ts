import type { SearchTestData } from "./interfaces.js";

export const searchTestData: SearchTestData[] = [
    {
        input: "puppy",
        expectedTitle: "Puppy - Wikipedia"
    },
    {
        input: "apple",
        // Typo in Apple to show trace
        expectedTitle: "Appple - Wikipedia"
    }
];