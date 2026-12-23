const array = [10, 20, 30, 10, 30, 4, 32];
const numbers = new Set(array);

numbers.add(54);

for (let num of numbers) {
    console.log(num);
}

const userMap = new Map();

userMap.add("Drew", { name: "Drew", city: "Chicago" });

userMap.get("Drew");