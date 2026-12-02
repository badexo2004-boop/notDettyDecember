function calculateWage(successfulDelivery) {
  let amountPerParcel = 0;

  if (successfulDelivery < 50) {
    amountPerParcel = 160;
  } else if (successfulDelivery >= 50 && successfulDelivery <= 59) {
    amountPerParcel = 200;
  } else if (successfulDelivery >= 60 && successfulDelivery <= 69) {
    amountPerParcel = 250;
  } else if (successfulDelivery >= 70) {
    amountPerParcel = 500;
  }

  let wage = successfulDelivery * amountPerParcel + 5000;
  return wage;
}

let successfulDelivery = Number(prompt("Enter number of successful delivery: "));
console.log("Rider's Wage is: " + calculateWage(successfulDelivery));
