package ToCharArray;

public class ReverseEverySecondWord {
    public static void main(String[] args) {
        String str = "Java is very powerful";
        String[] words = str.split(" ");
        // split(" ") breaks the sentence into words using space as a separator.

        String result = "";

        for (int i = 0; i < words.length; i++) {
            if (i % 2 == 1) { // every second word
                char[] chars = words[i].toCharArray();

                for (int j = chars.length - 1; j >= 0; j--) {
                    result += chars[j];

                }

                // Converts the word (e.g., "is") into characters.

                // Loops backward to add each character in reverse order.

                // "is" → "si"

                // "powerful" → "lufrewop"

            } else {
                // If not a “second” word
                // Just add the word as-is (no reversal).
                result += words[i];
            }
            result += " ";
            // Just add the word as-is (no reversal).
        }
        System.out.println("Modified sentence: " + result.trim());
        // System.out.println("Modified sentence: " + result.trim());
    }
}
