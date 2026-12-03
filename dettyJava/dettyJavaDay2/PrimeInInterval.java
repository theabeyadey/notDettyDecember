import java.util.Scanner;

public class PrimeInInterval {
    public static void main(String[] args) {
        Scanner inputNumber = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int givenNumber = inputNumber.nextInt();

        System.out.println("Prime numbers between 1 and " + givenNumber + ":");

        for (int numberCount = 1; numberCount <= givenNumber; numberCount++) {
            if (primeDeterminant(numberCount)) {
                System.out.println(numberCount);
            }
        }
        
        inputNumber.close();
    }

    public static boolean primeDeterminant(int enteredNumber) {
        int counter = 0;

        for (int count = 1; count <= enteredNumber; count++) {
            if (enteredNumber % count == 0) {
                counter++;
            }
        }

        return counter == 2;
    }
}

