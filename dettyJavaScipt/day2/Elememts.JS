function secondLargest(numbers) {
  let largest = numbers[0];
  let secondLargest = numbers[0];

  for (let userInput = 0; userInput < numbers.length; userInput++) {
    let number = numbers[userInput];
    if (number > largest) {
      secondLargest = largest;
      largest = number;
    } else if (number > secondLargest && number !== largest) {
      secondLargest = number;
    }
  }
  return secondLargest;
}

function countNegatives(numbers) {
  let count = 0;
  for (let userInput = 0; userInput < numbers.length; userInput++) {
    if (numbers[userInput] < 0) {
      count = count + 1;
    }
  }
  return count;
}

let numbers = [5, 9, -2, 9, 7, -4];

console.log("Second largest = " + secondLargest(numbers));
console.log("Number of negatives = " + countNegatives(numbers));
