import java.util.Scanner;

public class LogisticsPerformanceDeterminant {
    public static void main(String[] args) {

        Scanner inputOrders = new Scanner(System.in);

        System.out.print("Hey rider! How many orders did you complete today?: ");
        int deliverysToday = inputOrders.nextInt();

        int basePay = 5000;

        int ridersPayment = deliveryPerfomance(deliverysToday);
        System.out.println("You have earned a sum of " + ridersPayment + " for " + deliverysToday + " successful deliveries today and included basepay of " + basePay + " we go again and earn more tomorrow.");
    }
    
    public static int deliveryPerfomance(int ordersCompleted) {
        int basePay = 5000;
        int dailyDeliveryTarget = 100;
        int expectedPayment = 0;
        
        if (ordersCompleted > 100) {
            System.out.println("Please enter a valid completed delivery.");
            System.exit(0);
        }
        else if (ordersCompleted >= 70) {
            expectedPayment += ordersCompleted * 500 + 5000;
        }
        else if (ordersCompleted > 59 && ordersCompleted < 70) {
            expectedPayment += ordersCompleted * 250 + 5000;
        }
        else if (ordersCompleted > 49 && ordersCompleted < 60) {
            expectedPayment += ordersCompleted * 200 + 5000;
        }
        else if (ordersCompleted > 0 && ordersCompleted < 50) {
            expectedPayment += ordersCompleted * 160 + 5000;
        } 
        else if (ordersCompleted == 0) {
            expectedPayment += ordersCompleted * 0 + 5000;
        }
        else {
            System.out.println("Please enter a valid completed delivery.");
            System.exit(0);
        }

        return expectedPayment;
        
    }

}
