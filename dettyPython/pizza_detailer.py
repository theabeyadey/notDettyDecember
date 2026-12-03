pizza_menu = """
Welcome to Iya Mariam Pizza Mobile App
-------------------------------------------------------------
Pizza Type    | Number of Slices | Price per Box
Sapa Size     | 4                | 2,500
Small Money   | 6                | 2,900
Big Boys      | 8                | 4,000
Odogwu Size   | 12               | 5,200
-------------------------------------------------------------

""";

print(pizza_menu);

number_of_people = int(input("How many people are expecting at your birthday?: "));
pizza_type = int(input("What Pizza Type do you prefer? (1-4): "));

def pizza_option_tool(people_number, pizza_choice):
    number_of_slices = 0;
    price_per_box = 0;
    selected_pizza = "";

    match pizza_choice:
        case 1:
            selected_pizza = "Sapa Size";
            number_of_slices = 4;
            price_per_box = 2500;

        case 2:
            selected_pizza = "Small Money";
            number_of_slices = 6;
            price_per_box = 2900;
            
        case 3:
            selected_pizza = "Big Boys";
            number_of_slices = 8;
            price_per_box = 4000;

        case 4:
            selected_pizza = "Odogwu Size";
            number_of_slices = 12;
            price_per_box = 5200;

        case _:
            print("Invalid Pizza Selection!");
        

    number_of_boxes = (people_number // number_of_slices);
    total_slices = number_of_boxes * number_of_slices;
    left_over_slices = total_slices - people_number;
    total_price = number_of_boxes * price_per_box;

    return selected_pizza, number_of_boxes, left_over_slices, total_price


pizzDetails = pizza_option_tool(number_of_people, pizza_type)

print("You selected: " + selected_pizza);
print("Number of boxes to buy: " + number_of_boxes);
print("Number of leftover slices: " + left_over_slices);
print("Total price: N" + total_price);
