let balance = 1000;
let choice = 0;

while (choice !== 4) {
  console.log("1. Deposit");
  console.log("2. Withdraw");
  console.log("3. Check Balance");
  console.log("4. Exit");
  choice = Number(prompt("Enter choice: "));

  if (choice === 1) {
    let amount = Number(prompt("Enter amount to deposit: "));
    balance = balance + amount;
    console.log("Deposited. New balance = " + balance);
  } else if (choice === 2) {
    let amount = Number(prompt("Enter amount to withdraw: "));
    if (amount > balance) {
      console.log("Not enough balance");
    } else {
      balance = balance - amount;
      console.log("Withdrawn. New balance = " + balance);
    }
  } else if (choice === 3) {
    console.log("Balance = " + balance);
  } else if (choice === 4) {
    console.log("Thank you. Bye");
  } else {
    console.log("Invalid choice");
  }
}
