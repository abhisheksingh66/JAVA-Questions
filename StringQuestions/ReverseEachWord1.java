package StringQuestions;


public class ReverseEachWord1 {
    public static void main(String[] args) {
        String str = "Hello world java ";

        String[] words = str.split(" ");

        // split(" ") divides the string wherever a space occurs.
        // Returns an array of words.

        String result = "";
        // an empty string to store the final answer

        for (String w : words) {
            // This for-each loop goes through each word from the array:

            String reversedWord = "";
            for (int i = w.length() - 1; i >= 0; i--) {
                reversedWord += w.charAt(i);

            }
            // Adds the reversed word (plus a space) to the result string.
            result += reversedWord + " ";
        }
        System.out.println("Original: " + str);
        System.out.println("Reversed Words: " + result.trim());
    }
}
