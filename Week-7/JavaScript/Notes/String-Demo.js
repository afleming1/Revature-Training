let url = "https://dummyjson.com        ";
console.log("Before Trim: " + url);
console.log("After Trim: " + url.trim());

let upperCaseAlphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
console.log("Before Lowercase: " + upperCaseAlphabet);
console.log("After Lowercase: " + upperCaseAlphabet.toLowerCase());

let lowerCaseAlphabet = "abcdefghijklmnopqrstuvwxyz";
console.log("Before Uppercase: " + lowerCaseAlphabet);
console.log("After Uppercase: " + lowerCaseAlphabet.toUpperCase());

let doesContain = "Hello World!";
console.log("Does the string contain 'World'? " + doesContain.includes("World"));
console.log("Does the string contain 'world'? " + doesContain.includes("world"));

let logLine = 'GET https://dummyjson.com/products/1 200';
const splitLogLine = logLine.split(" ");
console.log("Splitting the string into an array: " + splitLogLine);

for (let i = 0; i < splitLogLine.length; i++) {
    console.log("Element at index " + i + ": " + splitLogLine[i]);
}

let oldString = "Hello World!";
let newString = oldString.replace("World", "Universe");
console.log("Old String: " + oldString);
console.log("New String: " + newString);

let fileName = "document.pdf";
let extension = fileName.slice(-3);
console.log(`File: ${fileName} has extension: ${extension}`);

let helloString = "Hello World!";
console.log(`Character "l" found at index: ${helloString.indexOf("l")}`);