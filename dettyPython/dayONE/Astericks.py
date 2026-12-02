class Astericks:

    def main(self):
        numbers = []
        number = 0

        print("Enter numbers from 1 to 15")

        while number != 22:
            number = int(input("Enter number (22 to stop): "))

            if number != 22:
                if number >= 1 and number <= 15:
                    numbers.append(number)
                else:
                    print("Please enter 1 to 15")

        print("DONE")

        for position in range(len(numbers)):
            for count in range(numbers[position]):
                print("*", end="")
            print()

astericks = Astericks()
astericks.main()
