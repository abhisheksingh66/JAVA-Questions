package ToCharArray;

public class EncodeString {
    public static void main(String[] args) {
        String str = "hello";
        char[] ch = str.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            ch[i] = (char) (ch[i] + 2);

            // Each character has an ASCII value (a numeric representation).

            // By adding 2, we move 2 positions forward in the ASCII table.

            // (char) converts the new number back into a character.

        }
        System.out.println("Encoded string: " + new String(ch));
    }
}
