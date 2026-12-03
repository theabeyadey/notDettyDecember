import sys

entered_number = int(input("Enter a number (Enter 22 to stop): "))

if (entered_number < 1 or entered_number > 15):
    sys.exit()

elif (entered_number >= 1 and entered_number <= 15 ):

    all_asteriks = "";
    while int(entered_number) != 22:
        if int(entered_number) >= 1 and int(entered_number) <= 15:
            for asteriks in range(int(entered_number)):
                all_asteriks += "*"; 

            all_asteriks += "\n"; 

        else:
            print("Invalid Input");

        entered_number = input("Enter a number (Enter 22 to stop): ")
    
    print(all_asteriks, sep=" ")

else:
    print("Invalid input")




