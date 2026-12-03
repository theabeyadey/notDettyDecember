import java.util.Scanner;

public class LoveDeterminant {
	public static void main(String[] args) {
		
        Scanner inputPetals = new Scanner(System.in);

        System.out.print("Enter the partner 1 flower petals number: ");
        int partnerOne = inputPetals.nextInt();

        System.out.print("Enter the partner 2 flower petals number: ");
        int partnerTwo = inputPetals.nextInt();

        boolean result = inLove(partnerOne, partnerTwo);
        
        if (result) {
            System.out.println("Hurray! Partner 1 & partner 2 are in love.");
        }
        else {
            System.out.println("Ops! Partner 1 & partner 2 are not in love.");
        }
        
	}
    public static boolean inLove(int numberOne, int numberTwo) {
        boolean loveDerterminant;

        if (numberOne % 2 == 0 && numberTwo % 2 != 0) {
            loveDerterminant = true;
        }
        else if (numberOne % 2 != 0 && numberTwo % 2 == 0) {
            loveDerterminant = true;
        } 
        else {
            loveDerterminant = false;       
        }

        return loveDerterminant;

    }

}
