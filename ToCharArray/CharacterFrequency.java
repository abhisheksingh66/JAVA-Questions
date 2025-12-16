package ToCharArray;

public class CharacterFrequency {
    public static void main(String[] args) {
        String str = "banana";

        char[] ch = str.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            int count = 1;
            // We start with count = 1 (since the current character appears at least once).
            if (ch[i] == '0') {
                continue;
                // We use '0' (zero character) as a marker to mean “this character is already
                // counted.”
                // So if a character is marked '0', we skip it to avoid counting duplicates
                // again.

            }
            for (int j = i + 1; j < ch.length; j++) {
                // This loop starts from the next position (i + 1) and checks if any later
                // characters match the current one.
                if (ch[i] == ch[j]) {
                    count++;
                    ch[j] = '0';
                    // Replace that character with '0' so it won’t be counted again later.

                }
            }
            if (ch[i] != '0')
                System.out.println(ch[i] + " -> " + count);
        }
    }
}



// Outer loop → pick one char

// Inner loop → count duplicates

// Mark duplicates as '0'

// Skip already counted characters

// Print frequency only once per unique character