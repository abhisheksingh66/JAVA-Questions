package MasterList;

public class ValidAnagram1 {
    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        s1 = s1.replaceAll("\\s", "").toLowerCase();
        s2 = s2.replaceAll("\\s", "").toLowerCase();

        boolean isAnagram = true;
        boolean[] visited = new boolean[s2.length()];

        if (s1.length() != s2.length()) {
            System.out.println("Not an anamgra");
            return;

        }

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);
            boolean found = false;

            for (int j = 0; j < s2.length(); j++) {
                if (ch == s2.charAt(j) && !visited[j]) {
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
            System.out.println(s1 + " and " + s2 + " are anagrams.");
        } else {
            System.out.println(s1 + " and " + s2 + " are not anagrams.");
        }

    }
}
