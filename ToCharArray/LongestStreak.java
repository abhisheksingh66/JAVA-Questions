package ToCharArray;

public class LongestStreak {
    public static void main(String[] args) {
        // (Find longest run of same character, like “aaabbccccd” → c occurs 4 times)

        String str = "aaabbccccd";
        char[] ch = str.toCharArray();

        char maxChar = ch[0];
        int maxCount = 1, count = 1;

        for (int i = 1; i < str.length(); i++) {
            if (ch[i] == ch[i - 1]) {
                count++;
                // If current char = previous char → increase streak

            } else {
                count = 1;
                // Else → reset streak to 1
            }

            if (count > maxCount) {
                maxCount = count;
                maxChar = ch[i];
            }

        }
        System.out.println("Longest streak: " + maxChar + " → " + maxCount);
    }
}
