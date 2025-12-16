package StringQuestions;


public class ReverseSentence {
    public static void main(String[] args) {

        // Use charAt(i) → when working with characters inside one string.
        // Use words[i] → when working with words inside an array of strings.

        String str = "Hello World Java";

        // Step 1: Split the sentence into words
        String[] words = str.split(" ");

        // Step 2: Initialize an empty string for result
        String result = "";

        // Step 3: Loop backward through the words array

        for (int i = words.length - 1; i >= 0; i--) {
            result += words[i] + " ";

        }
        // Step 4: Print the result (trim removes last extra space)
        System.out.println("Original: " + str);
        System.out.println("Reversed Sentence: " + result.trim());

    }
}
