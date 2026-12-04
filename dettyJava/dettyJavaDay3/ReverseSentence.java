import java.util.Arrays;

public class ReverseSentence {
    public static String[] stringToArray(String sentence) {
        return sentence.split(" ");
    }

    public static void main(String[] args) {
        System.out.println(Arrays.toString(stringToArray("I love programming")));

    }
}

