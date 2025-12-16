package StringQuestions;
public class DuplicateCharacters {
    public static void main(String[] args) {
        String str = "programming";

        // Convert the string into a character array
        char[] ch = str.toCharArray();
        // chars = ['p','r','o','g','r','a','m','m','i','n','g']

        // Outer loop → picks each character one by one
        for (int i = 0; i < ch.length; i++) {
            int count = 1;
            // We assume the current character (e.g., chars[i]) appears at least once —
            // itself.
            // We’ll later check if it appears again in the rest of the string.

            if (ch[i] == '0') {
                // Skips letters already processed (duplicates).
                continue;
            }

            for (int j = i + 1; j < ch.length; j++) {
                if (ch[i] == ch[j]) {
                    count++;
                    // Marks the second (duplicate) occurrence as already counted.
                     // mark as counted
                    ch[j] = '0';

                }

            }

            if (count > 1)
                System.out.print(ch[i] + " ");
        }

    }
}
