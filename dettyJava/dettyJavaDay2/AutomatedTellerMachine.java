
import java.util.Scanner;

public class AutomatedTellerMachine {
    public static void main(String[] args) {

        Scanner inputValue = new Scanner(System.in);

        String atmMenu = """

            Welcome to Horixon Bank NG
            ----------------------------
            Select an option to continue
            ----------------------------
            Press 1 to Deposit.
            Press 2 to Withdraw.
            Press 3 to Check Balance.
            Press 4 to Exit.
            ----------------------------

            """;

        int initialBalance = 1000;
        int choiceNumber;

        do {
            System.out.println(atmMenu);

            System.out.print("Enter your choice: ");
            choiceNumber = inputValue.nextInt();

            if (choiceNumber == 4) {
                System.out.println("Thank you for banking with Horixon Bank");
                break;
            }

            initialBalance = atmOptions(choiceNumber, initialBalance, inputValue);

        } while (choiceNumber != 4);

        inputValue.close();
    }

    public static int atmOptions(int choiceNumber, int initialBalance, Scanner inputValue) {

        switch (choiceNumber) {

            case 1:
                System.out.print("Enter amount to deposit: ");
                int depositAmount = inputValue.nextInt();

                if (depositAmount > 0) {
                    initialBalance += depositAmount;
                    System.out.println("Deposit successful!");
                    System.out.println("New Balance: ₦" + initialBalance);
                } else {
                    System.out.println("Invalid deposit amount.");
                }
                break;

            case 2:
                System.out.print("Enter amount to withdraw: ");
                int withdrawalAmount = inputValue.nextInt();

                if (withdrawalAmount <= 0) {
                    System.out.println("Invalid withdrawal amount.");
                } else if (withdrawalAmount > initialBalance) {
                    System.out.println("Insufficient balance!");
                } else {
                    initialBalance -= withdrawalAmount;
                    System.out.println("Withdrawal successful!");
                    System.out.println("Remaining Balance: ₦" + initialBalance);
                }
                break;

            case 3:
                System.out.println("Your Current Balance is: ₦" + initialBalance);
                break;

            default:
                System.out.println("Invalid option! Please select between 1 and 4.");
        }

        return initialBalance;
    }
}
