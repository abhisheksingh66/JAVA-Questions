package StringQuestions;
public class ReverseEachWord2 {
    public static void main(String[] args) {
        String str = "Hello World Java";

        String[] words = str.split(" ");
        // This will store the final reversed sentence.
        String result = " ";

        // A for-each loop that processes each word separately.
        for (String w : words) {
            // Before reversing, we make an empty string to hold the reversed version of
            // each word.
            String reversed = " ";

            for (int i = w.length()-1; i >= 0; i--) {
                reversed += w.charAt(i);

            }
            result += reversed + " ";
        }

        System.out.println("Original: " + str);
        System.out.println("Reversed Each Word: " + result.trim());

    }
}
