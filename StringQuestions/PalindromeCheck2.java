package StringQuestions;


public class PalindromeCheck2 {
    public static void main(String[] args) {
        String str = "level";

        // Initially, we assume the string is a palindrome unless we find a mismatch.?
        boolean isPalindrome = true;

        int left = 0;
        int right = str.length() - 1;

        // left starts from the beginning of the string (index 0).
        // right starts from the end of the string (length - 1).

        while (left < right) {
            if (str.charAt(left) != str.charAt(right)) {
                isPalindrome = false;
                break;

            }
            left++;
            right--;

        }

        if (isPalindrome)
            System.out.println(str + " is a Palindrome");
        else
            System.out.println(str + " is NOT a Palindrome");

    }
}
