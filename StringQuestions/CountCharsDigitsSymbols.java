package StringQuestions;
public class CountCharsDigitsSymbols {
    public static void main(String[] args) {
        String str = "Hello123@#World";

        // These are counters used to store how many of each type are found while
        // looping through the string.
        int letters = 0, digit = 0, special = 0;

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);
            // charAt(i) gets the character at position i in the string.

            if (Character.isLetter(ch)) {
                letters++;
            } else if (Character.isDigit(ch)) {
                digit++;

            } else {
                special++;
            }

        }
        System.out.println("Letters: " + letters);
        System.out.println("Digits: " + digit);
        System.out.println("Special Characters: " + special);
    }
}
