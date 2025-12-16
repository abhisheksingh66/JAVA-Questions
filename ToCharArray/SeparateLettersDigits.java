package ToCharArray;

public class SeparateLettersDigits {
    public static void main(String[] args) {
        String str = "a1b2c3d4";
        char[] chars = str.toCharArray();

        String letter = "", digit = "";

        for (char c : chars) {
            if (Character.isDigit(c)) {
                digit += c;

            } else if (Character.isLetter(c)) {
                letter += c;

            }

        }
        System.out.println("Letters: " + letter);
        System.out.println("Digits: " + digit);
    }
}
