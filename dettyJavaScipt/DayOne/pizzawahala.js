let numberOfPeople = Number(prompt("Number of People: "));
let pizzaType = prompt("Pizza type (Sapa size / Small Money / Big boys / Odogwu): ");

let slicesPerBox = 0;
let pricePerBox = 0;

if (pizzaType === "Sapa size") {
  slicesPerBox = 4;
  pricePerBox = 2500;
} else if (pizzaType === "Small Money") {
  slicesPerBox = 6;
  pricePerBox = 2900;
} else if (pizzaType === "Big boys") {
  slicesPerBox = 8;
  pricePerBox = 4000;
} else if (pizzaType === "Odogwu") {
  slicesPerBox = 12;
  pricePerBox = 5200;
}

let numberOfBoxes = Math.ceil(numberOfPeople / slicesPerBox);
let leftOver = numberOfBoxes * slicesPerBox - numberOfPeople;
let price = numberOfBoxes * pricePerBox;

console.log("Number of boxes of pizza to buy = " + numberOfBoxes + " boxes");
console.log("Number left over slices after serving = " + leftOver + " slices");
console.log("Price = " + price);
