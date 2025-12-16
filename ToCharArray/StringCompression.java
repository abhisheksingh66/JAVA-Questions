package ToCharArray;

public class StringCompression {
    public static void main(String[] args) {
        String str = "aaabbccccd";
        char[] ch = str.toCharArray();

        String result = "";
        int count = 1;

        for (int i = 0; i < ch.length - 1; i++) {
            if (ch[i] == ch[i + 1]) {
                count++;

                // If current character = next character, increase the count.
                // Example: 'a' == 'a' → count = 2, then 3.

            } else {
                result += ch[i] + "" + count;
                count = 1;

                // If they are different, add the character and its count to result.
                // Example: when 'a' != 'b',
                // → append "a3" to result,
                // → reset count = 1 for the next character.
            }

        }
        result += ch[ch.length - 1] + "" + count;

        // After the loop ends, the last group hasn’t been added yet.
        // So we append the final character + its count.

        System.out.println("Compressed: " + result);
    }
}
