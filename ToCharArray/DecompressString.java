package ToCharArray;

public class DecompressString {
    public static void main(String[] args) {
        String compressed = "a3b2c4";

        char[] ch = compressed.toCharArray();

        String result = "";

        for (int i = 0; i < ch.length; i++) {

            if (Character.isLetter(ch[i])) {
                // If it's a letter, the next character is expected to be its count.

                int count = ch[i + 1] - '0';
                // 👉 '3' - '0' gives 3 (because '3' has ASCII value 51, '0' is 48 → 51 - 48 =
                // 3).
                // This is a common way to convert a digit character to an integer.

                for (int j = 0; j < count; j++) {
                    result += ch[i];
                    // If count = 3 and chars[i] = 'a',
                    // then this loop adds 'a' three times → "aaa".

                    // 'a' + "3" → "aaa"

                    // 'b' + "2" → "bb"

                    // 'c' + "4" → "cccc"
                }

            }
        }
        System.out.println("Decompressed: " + result);
    }
}
