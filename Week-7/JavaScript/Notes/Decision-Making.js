if (a > b) { // Every logical expression already evaluates to a boolean value (true or false)

}

let a = 10;
let b = 5;

if (a + b - 10 / 100) { // Arithmetic expression always evaluates to a value. 0 or -0 is falsy

}

if ("") { // Empty string is falsy along with null, undefined, NaN, 0, and -0. All other values are truthy.

}

if ("0") { // "0" is a non-empty string, so it is truthy along with "false", [], {}, and any other non-empty string.

}