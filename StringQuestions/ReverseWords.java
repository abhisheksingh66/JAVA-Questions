package StringQuestions;
public class ReverseWords {
    public static void main(String[] args) {
        String str = "Java is fun";

        String reversed = ""; // final sentence with reversed words
        String word = ""; // stores characters of current word

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            // We check every character in "Java is fun" one by one.

            if (ch != ' ') {
                word = ch + word; // reverse the current word
            } else {
                reversed += word + " ";
                word = "";
                // When space found → add reversed word to final string

                // Appends reversed word (like "avaJ ")

                // Resets word for the next one.
            }
        }

        reversed += word; // add the last word
        System.out.println("Reversed words: " + reversed);
    }
}
