package ToCharArray;

public class RemoveDigits {
    public static void main(String[] args) {
        String str = "J4a7v9a2025";
        char[] chars = str.toCharArray();

        String result = "";

        for (char c : chars) {
            if (!Character.isDigit(c)) {
                // Character.isDigit(ch) returns true if the character is a digit (‘0’–‘9’).
                // So !Character.isDigit(ch) means:
                // “If the character is not a digit, then keep it.”
                result += c;

            }

        }
         System.out.println("After removing digits: " + result);
    }
}
