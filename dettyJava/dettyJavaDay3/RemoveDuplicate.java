public class RemoveDuplicate {

    public static int[] removeDuplicateIn(int[] numbers) {
        int[] temporaryArray = new int[numbers.length];
        int uniqueCount = 0;

        for (int currentIndex = 0; currentIndex < numbers.length; currentIndex++) {
            boolean isDuplicate = false;

            for (int checkIndex = 0; checkIndex < uniqueCount; checkIndex++) {
                if (numbers[currentIndex] == temporaryArray[checkIndex]) {
                    isDuplicate = true;
                    break;
                }
            }

            if (!isDuplicate) {
                temporaryArray[uniqueCount] = numbers[currentIndex];
                uniqueCount++;
            }
        }

        int[] uniqueNumbers = new int[uniqueCount];
        for (int copyIndex = 0; copyIndex < uniqueCount; copyIndex++) {
            uniqueNumbers[copyIndex] = temporaryArray[copyIndex];
        }

        return uniqueNumbers;
    }
}
