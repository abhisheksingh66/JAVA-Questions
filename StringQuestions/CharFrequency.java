package StringQuestions;

public class CharFrequency {
    public static void main(String[] args) {
        String str = "banana";

        // Ensures that uppercase and lowercase letters are treated the same
        str = str.toLowerCase();

        // This loop picks each letter:
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (str.indexOf(ch) == i) {
                // It returns the first index where that character appears in the string.
                // This ensures we count 'b', 'a', 'n' only once — at their first occurrence.

                int count = 0;
                for (int j = 0; j < str.length(); j++) {
                    if (str.charAt(j) == ch)
                        count++;

                    // runs through the entire string again
                    // and increases count every time that character appears.
                }
                System.out.println(ch + " = " + count);
            }

        }

    }
}
