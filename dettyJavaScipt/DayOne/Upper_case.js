let input = prompt("Enter a sentence: ");

let smallLetters = "abcdefghijklmnopqrstuvwxyz";
let bigLetters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";

let result = "";

for (let count = 0; count < input.length; count++) {
  let letter = input.charAt(count);

  let position = smallLetters.indexOf(letter);

  if (position !== -1) {
    result = result + bigLetters.charAt(position);
  } else {
    result = result + letter;
  }
}

console.log(result);
