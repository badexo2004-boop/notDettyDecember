let number = Number(prompt("Enter a number: "));

let count = 0;
for (let userInput = 1; userInput <= number; userInput++) {
  if (number % userInput === 0) {
    count = count + 1;
  }
}

if (count === 2) {
  console.log(number + " is a prime number");
} else {
  console.log(number + " is not a prime number");
}

console.log("Prime numbers between 1 and " + number + ":");
for (let num = 2; num <= number; num++) {
  let factors = 0;
  for (let userInput = 1; userInput <= num; userInput++) {
    if (num % userInput === 0) {
      factors = factors + 1;
    }
  }
  if (factors === 2) {
    console.log(num);
  }
}
