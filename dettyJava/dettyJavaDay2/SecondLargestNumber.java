
public class Day02Dinner {

  
    public static Integer getSecondLargest(int[] numbers) {
        return getSecondLargest(numbers, true);
    }


    public static Integer getSecondLargest(int[] numbers, boolean distinctOnly) {

        Integer largestNumber = null;
        Integer secondLargestNumber = null;

        for (int number : numbers) {

            if (largestNumber == null || number > largestNumber) {

                secondLargestNumber = largestNumber;
                largestNumber = number;

            } else if ((distinctOnly ? number < largestNumber : number <= largestNumber)
                    && (secondLargestNumber == null || number > secondLargestNumber)) {

                secondLargestNumber = number;
            }
        }

        return secondLargestNumber;
    }


  
    public static int countNegativeNumbers(int[] numbers) {

        int negativeCounter = 0;

        for (int number : numbers) {

            if (number < 0) {
                negativeCounter++;
            }
        }

        return negativeCounter;
    }


    public static void main(String[] args) {

        int[] numbers = {10, 5, 20, 8, 20, 3, -4, -7, -2};

        Integer secondLargest = getSecondLargest(numbers);

        if (secondLargest != null) {
            System.out.println("Second Largest: " + secondLargest);
        } else {
            System.out.println("No second largest value exists.");
        }

        System.out.println("Negative Numbers: " + countNegativeNumbers(numbers));
    }
}

