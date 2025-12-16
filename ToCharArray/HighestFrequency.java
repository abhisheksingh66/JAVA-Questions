package ToCharArray;

public class HighestFrequency {
    public static void main(String[] args) {
        String str = "success";
        char[] chars = str.toCharArray();

        int maxCount = 0;
        char maxChar = ' ';

        // maxCount →Keeps track of the highest number of occurrences

        // maxChar → Stores the character that occurs the most

        for (int i = 0; i < chars.length; i++) { // Outer loop → iterate over each character

            int count = 1; // Initialize its count as 1 (it appears at least once)

            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    count++;

                    // Compares the current character chars[i] with every character after it.
                    // If they match → increment count.
                }
            }
            if (count > maxCount) {
                maxCount = count;
                maxChar = chars[i];
            }
        }
        System.out.println("Most frequent character: " + maxChar + " (" + maxCount + " times)");
    }
}
