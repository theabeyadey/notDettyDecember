public class Capitalizer {
    public static void main(String[] args) {
        
        String texts = "The lord is good";

        String result = Capitalizer.capitalizerTool(texts);
        System.out.println(result);
    }

    public static String capitalizerTool(String inputSentence) {
        String upperCaseSentence = "";

        for (int index = 0; index < inputSentence.length(); index++) {
           char extractedCharacter = inputSentence.charAt(index);

            if (extractedCharacter >= 'a' && extractedCharacter <= 'z') {
                char upperCase = (char)(extractedCharacter - 32);
                upperCaseSentence += upperCase;
            } else {
                upperCaseSentence += extractedCharacter;
            }
        }
        return upperCaseSentence;

    }
}
