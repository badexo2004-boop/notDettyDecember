class Logistics:

    def calculate_wage(self, successful_delivery):
        amount_per_parcel = 0

        if successful_delivery < 50:
            amount_per_parcel = 160
        elif successful_delivery >= 50 and successful_delivery <= 59:
            amount_per_parcel = 200
        elif successful_delivery >= 60 and successful_delivery <= 69:
            amount_per_parcel = 250
        elif successful_delivery >= 70:
            amount_per_parcel = 500

        wage = successful_delivery * amount_per_parcel + 5000
        return wage

successful_delivery = int(input("Enter number of successful delivery: "))

logistics = Logistics()
wage = logistics.calculate_wage(successful_delivery)

print("Rider's Wage is:", wage)
