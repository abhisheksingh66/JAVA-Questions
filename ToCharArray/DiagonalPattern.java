package ToCharArray;

public class DiagonalPattern {
    public static void main(String[] args) {
        String str = "HELLO";
        char[] chars = str.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            // This loop runs once for each character.

            // i represents the current row number (or character index).
            for (int j = 0; j < i; j++) {
                System.out.print(" ");

                // This prints spaces before each character.

                // The number of spaces increases as i increases.

            }

            System.out.println(chars[i]);
        }
    }
}
