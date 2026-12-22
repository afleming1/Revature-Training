// Topic 2: Development Environment

// Step 1: How .js File is Executed
console.log("Step 1: This file is being executed by Node.js");

// Step 2: File Structure
console.log("\n=== File & Folder Info ===");
console.log(`Current File: ${__filename}`);
console.log(`Current Folder: ${__dirname}`);
console.log(`Terminal CWD: ${process.cwd()}`);

// Step 3: Command-Line Arguments
console.log("\n=== Command-Line Arguments ===");
const args = process.argv.slice(2);
console.log(`Arguments Passed: ${args.length ? args : "(None)"}`);

// Step 4: Environment Variables
console.log("\n=== Environment Variables ===");
console.log(`BROWSER=${process.env.BROWSER || "(Not Set - Defaulting to Chrome)"}`);
console.log(`CI=${process.env.CI || "(Not Set - Running Locally)"}`);

// Step 5: Useful Console Methods
console.log("\n === Console Methods ===");
console.info("console.info() - Informational Message");
console.warn("console.warn() - Warning Message");
console.error("console.error() - Error Message");

console.table([
    { tool: 'node', purpose: "Runs JavaScript Files" },
    { tool: 'npm', purpose: "Installs Packages" },
    { tool: 'npx', purpose: "Runs Package Commands" }
]);

console.time("Loop");

let sum = 0;
for (let i = 0; i < 1_000_000; i++) {
    sum += i;
}

console.timeEnd("Loop");