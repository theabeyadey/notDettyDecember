import sys

deliverys_today = int(input("Hey rider! How many orders did you complete today?: "))

def delivery_perfomance(orders_completed):
    base_pay = 5000;
    daily_delivery_target = 100;
    expected_payment = 0;
        
    if (orders_completed > 100):
        print("Please enter a valid completed delivery.");
        sys.exit();

    elif (orders_completed >= 70):
        expected_payment += orders_completed * 500 + 5000;

    elif (orders_completed > 59 and orders_completed < 70):
        expectedPayment += orders_completed * 250 + 5000;
        
    elif (orders_completed > 49 and orders_completed < 60):
        expected_payment += orders_completed * 200 + 5000;

    elif (orders_completed > 0 and orders_completed < 50):
        expected_payment += orders_completed * 160 + 5000;
 
    elif (orders_completed == 0):
        expected_payment += orders_completed * 0 + 5000;

    else:
        print("Please enter a valid completed delivery.")
        sys.exit();

    return expected_payment;


riders_payment = delivery_perfomance(deliverys_today)
print("You have earned a sum of", riders_payment, "for", deliverys_today, "successful deliveries today and included basepay of N5000, we go again and earn more tomorrow.")
