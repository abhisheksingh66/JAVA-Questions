package ToCharArray;

import java.sql.Time;

public class ReverseVowels {
    public static void main(String[] args) {
        String str = "education";
        char[] chars = str.toCharArray();

        int left = 0, right = chars.length - 1;
        String vowels = "aeiouAEIOU";

        // left starts at the beginning (index 0).
        // right starts at the end (last index).
        // vowels holds all vowels (both lowercase and uppercase).

        while (left < right) {
            // We’ll move inward from both sides, swapping vowels when we find them
            if (vowels.indexOf(chars[left]) == -1) {
                left++;

                // indexOf() returns -1 if the character is not found in the vowel string.

                // So, if it’s not a vowel → move left forward.

            } else if (vowels.indexOf(chars[right]) == -1) {
                right--;
            } else {
                // both are vowels → swap them
                char temp = chars[left];
                chars[left] = chars[right];
                chars[right] = temp;
                left++;
                right--;
                // Time complexity: O(n) (each character is checked once).
            }
        }
        System.out.println("After reversing vowels: " + new String(chars));

    }
}
