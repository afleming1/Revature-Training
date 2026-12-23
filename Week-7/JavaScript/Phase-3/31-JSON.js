// Topic 31: JSON

const fs = require("node:fs");
const path = require("node:path");

// Step 1: JS Object vs JSON Text
console.log("=== Object vs JSON ===");

const userObject = {
    username: "admin",
    age: 30,
    active: true,
    tags: [
        "smoke"
    ],
    manager: null
};

const userJson = '{"username":"admin","age":30,"active":true,"tags":["smoke"],"manager":null}';

console.log(`Object Type: ${typeof userObject}`);
console.log(`JSON Type: ${typeof userJson}`);

// Step 2: JSON.stringify()
console.log("\n=== JSON.stringify() ===");
console.log(JSON.stringify(userObject));
console.log("\nPretty Printed (2 Spaces):");
console.log(JSON.stringify(userObject, null, 2));

console.log(`\nOnly Username & Age: ${JSON.stringify(userObject, ["username", "age"])}`);

// What Gets Lost
const tricky = {
    fn: () => "Hi",
    missing: undefined,
    date: new Date("2026-12-23-15%10:00:00Z"),
    nan: NaN
};

console.log(`Lost in Conversion: ${JSON.stringify(tricky)}`);