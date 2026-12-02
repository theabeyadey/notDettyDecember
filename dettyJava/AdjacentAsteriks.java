import java.util.Scanner;

public class AdjacentAsteriks {
    public static void main(String[] args) {

        Scanner inputNumber = new Scanner(System.in);
        System.out.print("Enter a number (Enter 22 to stop): ");
        int enteredNumber = inputNumber.nextInt();

        if (enteredNumber < 1 || enteredNumber > 15) {
            System.out.println("Invalid Input, Try Again");
            System.exit(0);
        }
        else if (enteredNumber >= 1 && enteredNumber <= 15) {
            int numberCounter = 1;
            String allAsteriks = ""; 

            while (enteredNumber != 22) {
                if (enteredNumber >= 1 && enteredNumber <= 15) {
                    for (int asterikCount = 1; asterikCount <= enteredNumber; asterikCount++) {
                        allAsteriks += "*";  
                    }
                    allAsteriks += "\n";
                } else {
                    System.out.println("Invalid Input");
                }

                System.out.print("Enter a number (Enter 22 to stop): ");
                enteredNumber = inputNumber.nextInt();
                numberCounter++;
            }

            
            System.out.print(allAsteriks);
        } else {
            System.out.println("Invalid Input");
        }
    }
}

