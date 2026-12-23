const user1 = {
    username: "standard_user",
    password: "secret_pass",
    isActive: true,
    "favorite-color": "blue"
};

const user2 = {
    username: "standard_user",
    password: "secret_pass",
    isActive: true,
    "favorite-color": "blue"
};

if (user1 === user2) {
    console.log("Equal");
} else {
    console.log("Not Equal");
}

function processUsers(user) {
    console.log("Inside processUser Function");

    //user["favorite-color"] = "red";
}

processUsers(user1);
console.log(`After Processing - User1: ${user1["favorite-color"]}`);

function isEqual(object1, object2) {
    const keys1 = Object.keys(object1);
    const keys2 = Object.keys(object2);

    if (keys1.length !== keys2.length) {
        return false;
    }

    keys1.every(key => Object.hasOwn(object2, key) && object1[key] === object2[key]);
}

if (isEqual(user1, user2)) {
    console.log("User1 is Equal to User2");
} else {
    console.log("User1 is Not Equal to User2");
}