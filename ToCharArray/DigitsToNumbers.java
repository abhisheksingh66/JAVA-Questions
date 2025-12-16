package ToCharArray;

public class DigitsToNumbers {
    public static void main(String[] args) {
        String str = "12345";

        char[] ch = str.toCharArray();
        int sum = 0;

        for (char c : ch) {
            // '0' to '9' are stored sequentially in ASCII (48–57)

            // In Java, characters are stored as ASCII values.

            // '0' has ASCII value 48, '1' = 49, '2' = 50, etc.
            int num = c - '0'; // Convert char digit to integer
            sum += num;

        }
        System.out.println("Sum of digits: " + sum);
    }
}
