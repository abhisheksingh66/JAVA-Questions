package ToCharArray;

public class MissingAlphabets {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over the dog";

        str = str.toLowerCase();
        char[] ch = str.toCharArray();

        boolean[] seen = new boolean[26];
        // This array keeps track of which letters (a–z) appear in the sentence.

        for (char c : ch) {
            if (c >= 'a' && c <= 'z') {
                seen[c - 'a'] = true;
                // The condition ch >= 'a' && ch <= 'z' ensures only letters are processed.
                // ch - 'a' gives the index of that letter:

                // 'a' - 'a' = 0

                // 'b' - 'a' = 1

                // 'z' - 'a' = 25

                // When ch = 't' → index 19 → seen[19] = true

                // When ch = 'h' → index 7 → seen[7] = true

            }
        }
            System.out.print("Missing letters: ");
            for (int i = 0; i < 26; i++) {
                if (!seen[i]) {
                    System.out.print((char) (i + 'a') + " ");
                    // (char)(i + 'a') converts the index back to the actual letter.

                    // Example: i = 0 → 'a', i = 1 → 'b', etc.
                }
            }

    }
}
