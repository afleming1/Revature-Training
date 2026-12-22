// Using the var keyword
console.log ('Value of a: ', a);

var a = 10;

function log() {
    var username = 'john'; // Function scope variable
}

if (a >= 10) {
    //var x = 40; // Block scope variable
}

// var a = 'Welcome'; You can redeclare a variable with var in the same scope

// console.log('Outside login function | Username: ', username);

// Using the let keyword creates block-scoped variables
let b = 10;
let x = 30; // Number
console.log("Type of x: ", typeof(x));

x = 'Welcome'; // String
console.log("Type of x: ", typeof(x));

//let b = 'Welcome'; You cannot redeclare a block-scoped variable with let in the same scope

// Using the const keyword creates block-scoped variables that cannot be reassigned. They are final variables.
const c = 10;
//const c = 'Welcome'; You cannot redeclare a block-scoped variable with const in the same scope

const user = { name: "admin" };
console.log(user.name);

let bigNo = 1234567890123456789012345678901234567890n; // BigInt
console.log("Type of bigNo: ", typeof(bigNo));

let someVar;
console.log("Type of someVar: ", typeof(someVar)); // undefined