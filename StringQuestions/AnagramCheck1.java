package StringQuestions;

public class AnagramCheck1 {
    public static void main(String[] args) {
        String str1 = "listen";
        String str2 = "silent";

        str1 = str1.replaceAll("\\s", "").toLowerCase();
        str2 = str2.replaceAll("\\s", "").toLowerCase();

        boolean[] visited = new boolean[26];
        boolean isAnagram = true;

        if (str1.length() != str2.length()) {
            System.out.println("Not an anagram");
            return;

        }

        for (int i = 0; i < str1.length(); i++) {
            char ch = str1.charAt(i);
            boolean found = false;

            for (int j = 0; j < str1.length(); j++) {
                if (ch == str1.charAt(j) && !visited[j]) {
                    visited[j] = true;
                    found = true;
                    break;

                }

            }

            if (!found) {
                isAnagram = false;
                break;

            }

        }
        if (isAnagram) {
            System.out.println(str1 + " and " + str2 + " are anagrams.");
        } else {
            System.out.println(str1 + " and " + str2 + " are not anagrams.");
        }
    }
}
