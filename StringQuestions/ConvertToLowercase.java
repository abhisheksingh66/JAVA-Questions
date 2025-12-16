package StringQuestions;
public class ConvertToLowercase {
    public static void main(String[] args) {
        // Convert Uppercase to Lowercase

        String str = "HELLO WORLD";
        String result = " ";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                result += (char) (ch + 32);

            } else {
                result += ch;
            }

        }
        System.out.println("Lowercase: " + result);
    }
}

// 'a' - 'A' = 32

// That means if you add 32 to an uppercase letter’s ASCII code,
// you get the lowercase version.

// Example:

// 'A' + 32 = 'a'

// 'B' + 32 = 'b'

// 'Z' + 32 = 'z'