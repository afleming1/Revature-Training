// Using the var keyword
console.log ('Value of a: ', a);

var a = 10;

function log() {
    var username = 'john'; // Function scope variable
}

if (a >= 10) {
    var x = 40; // Block scope variable
}

// var a = 'Welcome'; You can redeclare a variable with var in the same scope

console.log('Outside login function | Username: ', username);

// Using the let keyword creates block-scoped variables
let b = 10;
//let b = 'Welcome'; You cannot redeclare a block-scoped variable with let in the same scope

// Using the const keyword creates block-scoped variables that cannot be reassigned. They are final variables.
const c = 10;
//const c = 'Welcome'; You cannot redeclare a block-scoped variable with const in the same scope