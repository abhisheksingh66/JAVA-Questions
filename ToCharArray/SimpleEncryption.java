package ToCharArray;

public class SimpleEncryption {
    public static void main(String[] args) {
        String str = "hello";
        char[] chars = str.toCharArray();
        // This allows us to process each letter individually.

        for (int i = 0; i < chars.length; i++) {
            chars[i] = (char) (chars[i] + 3);
        }
        // Each character has a numeric ASCII value.

        // When you add 3, it moves 3 steps forward in the ASCII table.

        // Then (char) converts the number back to a character.

          String encrypted = new String(chars);
        System.out.println("Encrypted text: " + encrypted);

    }
}
