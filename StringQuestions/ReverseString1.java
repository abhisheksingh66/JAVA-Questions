package StringQuestions;

public class ReverseString1 {

    public static void main(String[] args) {
        String str = "Hello World java";

        // This creates an empty string to store the reversed result.

        // Initially:
        // reversed = ""

        // 3️⃣ for (int i = str.length() - 1; i >= 0; i--)

        // This is a loop that runs backward through the string.

        // Let's break it down:

        // str.length() → gives 4 (since "Java" has 4 letters)

        // str.length() - 1 → 3 → this is the last index

        // i-- → decreases i by 1 each time → moves backward through the string

        // So i goes from: 3 → 2 → 1 → 0

        String reversed = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);

            // str.charAt(i) → gives the character at index i.

            // reversed += ... → appends that character to the reversed string.
        }

        System.out.println("Original: " + str);
        System.out.println("Reversed: " + reversed);
    }

}