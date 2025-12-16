package ToCharArray;

public class MaxDigit {
    public static void main(String[] args) {
        // We have a string containing both letters and digits:
        String str = "a1b9c3d7";

        // Our goal is to find the maximum digit → here it’s 9.
        char[] ch = str.toCharArray();

        // Our goal is to find the maximum digit → here it’s 9.

        int max = -1;
        // Initialize max to -1 because digits range from 0–9, so any digit we find will
        // be greater than -1

        for (char c : ch) {
            if (Character.isDigit(c)) {
                // Check if the character is a digit:
                int num = c - '0';
                // This converts a digit character (like '7') to an integer value (7).
                if (num > max) {
                    max = num;
                }

            }

        }
        System.out.println("Maximum digit: " + max);
    }
}
