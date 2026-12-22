function greet(name) {
    console.log(`Hello ${name}!`);
}

greet("Drew");

function greet2(name) {
    return `Hello ${name}!`;
}

const greeting = greet2("Drew");
console.log(greeting);

function openPage(url, timeout = 30000) {
    console.log(`Opening: ${url} | Timeout: ${timeout}`);
}

openPage("http://localhost:8080");
openPage("http://localhost:8080", 10000);

function logSteps(testName, ...steps) {
    console.log(`Test: ${testName} | Steps: ${steps.join(", ")}`);
}

logSteps("Checkout", "Add to Cart", "Open Cart", "Pay");
logSteps("Checkout", "Add to Cart");

function multiplier(factor) {
    return (number) => number * factor;
}

const double = multiplier(2);

console.log(`Double: ${double(5)} | Typeof Double: ${typeof double}`);

const user = {
    firstName: "Drew",
    companyName: "Revature",

    display: function(arg1, arg2) {
        console.log(`Name: ${this.firstName}`);
        console.log(arguments.length);
    }
}

user.display();
console.log(this);

user.display(1, 2);

console.log(a);
var a = 10;

newGreet();

var newGreet = () => {
    console.log("Greeting...");
}