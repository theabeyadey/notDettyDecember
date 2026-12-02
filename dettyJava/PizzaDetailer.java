
import java.util.Scanner;

public class PizzaDetailer {

    public static void main(String[] main) {

        Scanner input = new Scanner(System.in);

        String pizzaMenu = """

            Welcome to Iya Mariam Pizza Mobile App
            -------------------------------------------------------------
            Pizza Type      |    Number of Slices     |   Price per Box

            Sapa Size       |            4            |         2,500
            Small Money     |            6            |         2,900
            Big Boys        |            8            |         4,000
            Odogwu Size     |            12           |         5,200

            -------------------------------------------------------------
            Kindly select a Pizza Type
            -------------------------------------------------------------
            Press 1 for Sapa Size.
            Press 2 for Small Money Size.
            Press 3 for Big Boys Size.
            Press 4 for Odogwu Size
            -------------------------------------------------------------

            """;

        System.out.println(pizzaMenu);

        System.out.print("How many people are expecting at your birthday?: ");
        int numberOfPeople = input.nextInt();

        System.out.print("What Pizza Type do you prefer? (1-4): ");
        int pizzaType = input.nextInt();

        pizzaOptionTool(numberOfPeople, pizzaType);

        input.close();
    }

    public static void pizzaOptionTool(int peopleNumber, int pizzaType) {

        int numberOfSlices = 0;
        int pricePerBox = 0;
        String selectedPizza = "";

        switch (pizzaType) {

            case 1 -> {
                selectedPizza = "Sapa Size";
                numberOfSlices = 4;
                pricePerBox = 2500;
            }

            case 2 -> {
                selectedPizza = "Small Money";
                numberOfSlices = 6;
                pricePerBox = 2900;
            }

            case 3 -> {
                selectedPizza = "Big Boys";
                numberOfSlices = 8;
                pricePerBox = 4000;
            }

            case 4 -> {
                selectedPizza = "Odogwu Size";
                numberOfSlices = 12;
                pricePerBox = 5200;
            }

            default -> {
                System.out.println("Invalid Pizza Selection!");
                return;
            }
        }

        int numberOfBoxes = 0;

        if (peopleNumber % numberOfSlices == 0) {
            numberOfBoxes = peopleNumber / numberOfSlices;
        }
        else {
            numberOfBoxes = (peopleNumber / numberOfSlices) + 1;
        }

        int totalSlices = numberOfBoxes * numberOfSlices;

        int leftoverSlices = totalSlices - peopleNumber;

        int totalPrice = numberOfBoxes * pricePerBox;

        System.out.println("You selected " + selectedPizza);

        System.out.println("Number of boxes to buy: " + numberOfBoxes);

        System.out.println("Number of leftover slices: " + leftoverSlices);

        System.out.println("Total price: N" + totalPrice);

    }

}

