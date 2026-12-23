console.log("First Message");

const timer = setTimeout(() => {
    console.log("Message After 10 Seconds");
}, 10000);

let count = 0;

const counter = setInterval(() => {
    count++;

    console.log(`Current Count: ${count}`);

    if (count === 20) {
        clearTimeout(timer);
        clearInterval(counter);
    }
}, 1000);