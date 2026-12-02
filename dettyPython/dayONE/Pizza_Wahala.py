class PizzaWahala:

    def main(self):
        number_of_people = int(input("Number of People: "))
        pizza_type = input("Pizza type (Sapa size / Small Money / Big boys / Odogwu): ")

        slices_per_box = 0
        price_per_box = 0

        if pizza_type == "Sapa size":
            slices_per_box = 4
            price_per_box = 2500
        elif pizza_type == "Small Money":
            slices_per_box = 6
            price_per_box = 2900
        elif pizza_type == "Big boys":
            slices_per_box = 8
            price_per_box = 4000
        elif pizza_type == "Odogwu":
            slices_per_box = 12
            price_per_box = 5200

        number_of_boxes = (number_of_people + slices_per_box - 1)
        left_over = number_of_boxes * slices_per_box - number_of_people
        price = number_of_boxes * price_per_box

        print("Number of boxes of pizza to buy =", number_of_boxes, "boxes")
        print("Number left over slices after serving =", left_over, "slices")
        print("Price =", price)

pizza = PizzaWahala()
pizza.main()
