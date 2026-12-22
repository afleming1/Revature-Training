const browsers = ["chromium", "firefox", "webkit"];

console.log(browsers.length);

// Array Destructuring Assignment
const [a, b, c] = browsers;

console.log(a);
console.log(b);
console.log(browsers.at(2));

browsers[3] = "safari";
console.log(`Array Values: [${browsers.join(", ")}]`);

// Add to End
browsers.push("brave");
console.log(`Array Values: [${browsers.join(", ")}]`);

// Remove From End
browsers.pop();
console.log(`Array Values: [${browsers.join(", ")}]`);

// Remove From Beginning
browsers.shift();
console.log(`Array Values: [${browsers.join(", ")}]`);

// Add to Beginning
browsers.unshift("chromium");
console.log(`Array Values: [${browsers.join(", ")}]`);

const numbers = [10, 20, 30, 45, 4, 1, 43, 2, 4];
numbers.sort((a, b) => a - b);

console.log(numbers);

// Remove First 4 Elements
numbers.splice(0, 4);
console.log(numbers);

// Add Numbers to Specified Position
const array = [1, 2, 3, 4];
numbers.splice(0, 0, ...array);
console.log(numbers);

//numbers.slice(0, 4);

let numberToFind = 4;
if (numbers.includes(numberToFind)) {
    console.log(`${numberToFind} Found at Position: ${numbers.indexOf(numberToFind)}`);
} else {
    console.log(`${numberToFind} Not Found`);
}

// Array of Objects
const users = [
    {
        username: "admin",
        password: "admin123",
        role: "Manager",
        isActive: true,
        address: {
            city: "Chicago",
            zipCode: "60601"
        }
    },
    {
        username: "admin",
        password: "admin123",
        role: "Manager",
        isActive: true,
        address: {
            city: "Valparaiso",
            zipCode: "46383"
        }
    },
    {
        username: "admin",
        password: "admin123",
        role: "Manager",
        isActive: false,
        address: {
            city: "La Quinta",
            zipCode: "92253"
        }
    }
];

// Basic For Loop
for (let i = 0; i < users.length; i++) {
    //console.log(users[0]);
}

// Enhanced For Loop
for (const user of users) {
    console.log(user.address);
}

const user = users[0];

for (const key in user) {
    console.log(`${key}: ${user[key]}`);
}

users.forEach(user => {
    console.log(`Username: ${user.username}`);
});

const activeUsers = users.filter(item => item.isActive);
console.log(activeUsers);

const listOfCities = users.map(item => item.address.city);
console.log(listOfCities);