// Topic 3: Variables and Constants

// Step 1: const Keyword - Values cannot be reassigned
const BASE_URL = "http://localhost";
const expectedTitle = "Home Page";
console.log(`Base URL: ${BASE_URL}`);
console.log(`Expected Title: ${expectedTitle}`);

// Step 2: let Keyword - Values that can change
let loginAttempts = 0;
loginAttempts = loginAttempts + 1;
loginAttempts += 1;
loginAttempts++;
console.log(`\nLogin Attempts After 3 Increments: ${loginAttempts}`);

// Step 3: const Objects CAN be Modified
const testUser = { username: 'Standard_User', role: 'Customer' };
testUser.role = "Admin";
console.log(`\nModified Const Object: ${testUser}`);

// Step 4: Block Scope
if (true) {
    const insideBlock = "I only exist inside the if-block";
    let alsoInside = "Me too";

    console.log(`\nInside Block: ${insideBlock} | ${alsoInside}`);
}

// Step 5: Why We Avoid var
if (true) {
    var leaky = "I escaped the block!";
}

console.log(`\nvar Leaked Out: ${leaky}`);

var status = "Passed";
var status = "Failed";
console.log(`var Re-Declared Silently: ${status}`);

// Step 6: Declaring Without a Value
let actualTitle;
console.log(`\nActual Title Before Assignment: ${actualTitle}`);
actualTitle = "Home Page";
console.log(`\nActual Title After Assignment: ${actualTitle}`);

// Step 7: Naming Conventions
const DEFAULT_TIMEOUT = 30000;
const loginButtonSelector = "#login";
class LoginPage {}

console.log(`\nNaming Examples: ${DEFAULT_TIMEOUT}, ${loginButtonSelector}, ${LoginPage.name}`);

console.log(`\nPreview - Expected URL: ${BASE_URL}/Inventory.html`);