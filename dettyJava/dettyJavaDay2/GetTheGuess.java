import java.util.Scanner;

public class GetTheGuess {
    public static void main(String[] args) {
        Scanner inputNumber = new Scanner(System.in);
        
        System.out.print("Enter a random number to guess the secret number: ");
        int guessedNumber = inputNumber.nextInt();
        

        int finalGuess = guessSimulator(guessedNumber, inputNumber);
        System.out.println("Final guess: " + finalGuess);
        
    }

    public static int guessSimulator(int randomNumber, Scanner inputNumber) {
        int secretNumber = 12;
        
        while (randomNumber != secretNumber) {
            if (randomNumber > secretNumber) {
                System.out.println("Your guess is too high");
            } else {
                System.out.println("Your guess is too low");
            }
            
            System.out.print("Enter a random number to guess the secret number: ");
            randomNumber = inputNumber.nextInt();
        }
        
        System.out.println("Hurray!!! You just got the guess");
        
        return randomNumber;
    }
}

