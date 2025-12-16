package StringQuestions;
public class RemoveDuplicates {
    public static void main(String[] args) {
        String str = "programming";

        char[] ch = str.toCharArray();

        String result = " ";

        for (char c : ch) {
            if (result.indexOf(c) == -1) {
                result += c;
                // 💡 String.indexOf(ch)
                // → returns the index of the character in the string
                // → returns -1 if the character is not found.

                // So:

                // If the character doesn’t exist yet in result, add it.

                // Otherwise, skip it.
            }

        }
        System.out.println("After removing duplicates: " + result);
    }
}
