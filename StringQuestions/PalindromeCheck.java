package StringQuestions;


public class PalindromeCheck {
    public static void main(String[] args) {
        String str = "madam";

        String reversed = "";

        // str.length() - 1 → starts from the last character.
        // charAt(i) → gets character at index i.
        // Each character is added to reversed.
        
        for (int i = str.length() - 1; i >= 0; i--) {
            reversed += str.charAt(i);

        }

        // Compare original and reversed strings
        if (str.equals(reversed)) {
            System.out.println(str + " is a Palindrome");
        } else {
            System.out.println(str + " is NOT a Palindrome");
        }
    }
}
