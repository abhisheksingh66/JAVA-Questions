package ToCharArray;

public class PalindromeCheck {
    public static void main(String[] args) {
        String str = "madam";

        char[] ch = str.toCharArray();

        boolean isPalindrome = true;

        for (int i = 0; i < ch.length; i++) {
            // 🧠 Why only length / 2?
            // Because when checking for a palindrome,
            // you only need to compare the first half of the string with the second half.
            // If the first half matches the reversed second half →
            // the whole string must be a palindrome.
            if (ch[i] != ch[ch.length - 1 - i]) {
                isPalindrome=false;
                break;


                // 🔸 When i = 0

                // 👉 str.charAt(i) → str.charAt(0) → 'm'
                // 👉 str.charAt(length - i - 1) → str.charAt(5 - 0 - 1) → str.charAt(4) → 'm'
                // ✅ Both are same → continue

                // first vs last

                // second vs second-last
            }

        }
         if (isPalindrome)
            System.out.println(str + " is a palindrome.");
        else
            System.out.println(str + " is not a palindrome.");
    }
}
