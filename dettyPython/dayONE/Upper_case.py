class UpperCase:

    def main(self):
        user_input = input("Enter a sentence: ")

        small_letters = "abcdefghijklmnopqrstuvwxyz"
        big_letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"

        result = ""

        for count in range(len(user_input)):
            letter = user_input[count]

            position = small_letters.find(letter)

            if position != -1:
                result = result + big_letters[position]
            else:
                result = result + letter

        print(result)

uppercase = UpperCase()
uppercase.main()
