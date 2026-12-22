const user = {
    username: "admin",
    password: "admin123",
    role: "Manager",
    isActive: true,
    address: {
        city: "Chicago",
        zipCode: "60601"
    }
};

const anotherUser = {
    ...user,
    role: "Trainer"
};

const config = Object.freeze({
    timeout: 4000,
    retries: 2
});

user.username = "Drew";
user.role = "Superadmin";

console.log(user.username);
console.log(user['username']);

console.log(user);

delete user.password;

console.log("After Delete: ", user);

// Check Property Exists or Not
console.log("email" in user);
console.log(Object.hasOwn(user, "email"));
console.log(user.email === undefined);

console.log(`Properties Count on User Object: ${Object.keys(user).length}`);
console.log("Keys and Values on User Object: ", Object.entries(user));

console.log(anotherUser.role);
console.log(anotherUser.address.city);

console.log("Config: ", config);