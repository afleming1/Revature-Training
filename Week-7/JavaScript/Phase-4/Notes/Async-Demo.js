function login(name, done) {
    setTimeout(() => {
        if (!name) {
            return done(new Error("Name is Required"));
        }

        console.log(`Successfully Logged In With Name: ${name}`);

        done(null, {
            id: 7,
            name
        });
    }, 5000);
}

function loadOrders(id, done) {
    setTimeout(() => done(null, ["ORDER-" + id]), 9000);
}

login("Drew", (error, user) => {
    if (error) {
        console.error(error.message);
    }

    loadOrders(user.id, (error, orders) => {
        if (error) {
            console.error(error.message);
        }

        console.log(`Orders Loaded: ${orders[0]}`);
    });
});

console.log("Attempting to Login...");