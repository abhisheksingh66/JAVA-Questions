package ToCharArray;

public class RemoveConsecutiveDuplicates {
    public static void main(String[] args) {
        String str = "aaabbcccdda";
        String result = "" + str.charAt(0);

        // Initialize result with the first character of the string.
        // str.charAt(0) gives 'a'.
        // So, result = "a".

        for (int i = 1; i < str.length(); i++) {
            // Start from index 1 (second character), since we already added the first one
            // to result.
            if (str.charAt(i) != str.charAt(i - 1)) {
                result += str.charAt(i);
                // If current character ≠ previous character,
                // → It means a new (non-duplicate) character has started.
                // → So we add it to result.
            }

        }
        System.out.println("After removing consecutive duplicates: " + result);
    }
}
