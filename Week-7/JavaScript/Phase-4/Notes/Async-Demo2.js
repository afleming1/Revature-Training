function login() {
    return new Promise((resolve, reject) => {
        console.log("Login  Started... \nHTTP Request Sent...");

        setTimeout(() => {
            //resolve({id: 1, name: "Drew"});

            reject(new Error("Something Went Wrong"));
        }, 5000);
    });
}

async function loginDemo() {
    try {
        const data = await login();

        console.log("Login Successful");
        console.log(data);
    } catch (error) {
        console.error(error.message);
    }
}

await loginDemo()

console.log("End of the Program");