
def atmOptions(choiceNumber, initialBalance):

    match choiceNumber:

        case 1:
            depositAmount = int(input("Enter amount to deposit: "))

            if depositAmount > 0:
                initialBalance += depositAmount
                print("Deposit successful!")
                print(f"New Balance: ₦{initialBalance}")
            else:
                print("Invalid deposit amount.")

        case 2:
            withdrawalAmount = int(input("Enter amount to withdraw: "))

            if withdrawalAmount <= 0:
                print("Invalid withdrawal amount.")

            elif withdrawalAmount > initialBalance:
                print("Insufficient balance!")

            else:
                initialBalance -= withdrawalAmount
                print("Withdrawal successful!")
                print(f"Remaining Balance: ₦{initialBalance}")

        case 3:
            print(f"Your Current Balance is: ₦{initialBalance}")

        case _:
            print("Invalid option! Please select between 1 and 4.")

    return initialBalance


atmMenu = """
Welcome to Horixon Bank NG
----------------------------
Select an option to continue
----------------------------
Press 1 to Deposit.
Press 2 to Withdraw.
Press 3 to Check Balance.
Press 4 to Exit.
----------------------------
"""

initialBalance = 1000

while True:

    print(atmMenu)

    choiceNumber = int(input("Enter your choice: "))

    if choiceNumber == 4:
        print("Thank you for banking with Horixon Bank NG.")
        break

    initialBalance = atmOptions(choiceNumber, initialBalance)

