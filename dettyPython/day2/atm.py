balance = 1000
choice = 0

while choice != 4:
    print("1. Deposit")
    print("2. Withdraw")
    print("3. Check Balance")
    print("4. Exit")
    choice = int(input("Enter choice: "))

    if choice == 1:
        amount = int(input("Enter amount to deposit: "))
        balance = balance + amount
        print("Deposited. New balance =", balance)
    elif choice == 2:
        amount = int(input("Enter amount to withdraw: "))
        if amount > balance:
            print("Not enough balance")
        else:
            balance = balance - amount
            print("Withdrawn. New balance =", balance)
    elif choice == 3:
        print("Balance =", balance)
    elif choice == 4:
        print("Thank you. Bye")
    else:
        print("Invalid choice")
