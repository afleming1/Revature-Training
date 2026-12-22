// Topic 1: Introduction to JavaScript

// Step 1: First JavaScript Statement
console.log("Hello from JavaScript!");

// Step 2: JavaScript Runtime
console.log("\n=== Runtime Check ===");
console.log(`Typeof Process: ${typeof process}`);
console.log(`Typeof Window: ${typeof window}`);
console.log(`Typeof Document: ${typeof document}`);

// Step 3: Node.js Runtime Information
console.log("\n=== Node.js Runtime Information ===");
console.log(`Node.js Version: ${process.version}`);
console.log(`V8 Engine Version: ${process.versions.v8}`);
console.log(`Operating System: ${process.platform}`);

// Step 4: Playwright Information
console.log("\n=== Playwright Context ===");
const playwrightBrowsers = ['chromium (V8)', 'firefox (SpiderMonkey)', 'webkit (JavaScriptCore)'];
console.log(`Playwright Can Drive: ${playwrightBrowsers.join(', ')}`);

// Step 5: Statements, Comments, Semicolons
const course = "JavaScript for Playwright";
console.log(`\nWelcome to ${course}!`);