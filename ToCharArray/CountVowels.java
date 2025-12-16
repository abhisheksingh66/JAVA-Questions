package ToCharArray;

public class CountVowels {
    public static void main(String[] args) {
        String str = "programming";

        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                if ("aeiouAEIOU".indexOf(ch) != -1) {
                    count++;
                      // “If this character is  a vowel”
                      
                    // “If the character is found in the string "aeiouAEIOU" (i.e., is a vowel)”

                    // If the character is found, indexOf() returns a value like 0, 1, 2, etc.
                    // → which is not equal to -1 ✅

                    // If the character is not found, indexOf() returns -1.
                    // → which fails the condition ❌

                }

            }

        }
        System.out.println("Vowels: " + count);
    }
}
