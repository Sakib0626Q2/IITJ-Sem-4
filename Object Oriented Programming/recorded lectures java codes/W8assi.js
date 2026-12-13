
console.log("===== PART 1: LEXICAL SCOPE =====");

let counter = 10;
const MAX_LIMIT = 50;

if (true) {
    let counter = 20;

    console.log(counter);
    console.log(MAX_LIMIT);
}

console.log(counter);

// Uncomment to test the error:
// MAX_LIMIT = 100;


console.log("\n===== PART 2: ARRAY OPERATIONS =====");

let inventory = ["Apples", "Bananas", "Cherries"];

inventory.push("Dates");
inventory.unshift("Apricots");
inventory.pop();
inventory.shift();

console.log(inventory);

const devices = "Laptop,Mouse,Keyboard,Monitor";

console.log(devices.split(",").reverse().join(" - "));


console.log("\n===== PART 3: STRICT EQUALITY =====");

console.log('5 == "5":', 5 == "5");
console.log('5 === "5":', 5 === "5");

console.log("null == undefined:", null == undefined);
console.log("null === undefined:", null === undefined);
