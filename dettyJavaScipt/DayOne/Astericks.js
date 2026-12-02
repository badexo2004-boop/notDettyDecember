let numbers = [];
let number = 0;

console.log("Enter numbers from 1 to 15");

while (number !== 22) {
  number = Number(prompt("Enter number (22 to stop): "));

  if (number !== 22) {
    if (number >= 1 && number <= 15) {
      numbers.push(number);
    } else {
      console.log("Please enter 1 to 15");
    }
  }
}

console.log("DONE");

for (let position = 0; position < numbers.length; position++) {
  let astericks = "";
  for (let count = 0; count < numbers[position]; count++) {
    astericks = astericks + "*";
  }
  console.log(astericks);
}
