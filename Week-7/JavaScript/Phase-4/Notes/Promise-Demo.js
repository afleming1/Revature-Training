/*
    Promise is an Object - Returns Async Task

    States:
    - Pending - No Outcome Yet
    - Fulfilled - Promise Resolved | Returns a Value
    - Rejected - Promise Failed With an Error
 */

const promise = new Promise((resolve, reject) => {
    console.log("Login Started... \nSending HTTP Request...");

    setTimeout(() => {
        resolve({ id: 1, name: "Drew" });

        //reject(new Error("Something Went Wrong..."));
    }, 5000);
});

setInterval(() => {
    console.log(promise);
}, 1000);

promise.then((data) => {
    console.log("Promise Fulfilled");
    console.log(`Login Successful: ${data}`);
}).catch((error) => {
    console.log(error.message);
});

console.log("End of Program");
