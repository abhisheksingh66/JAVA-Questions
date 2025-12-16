package ToCharArray;

public class ValidAnagram {
    public static void main(String[] args) {
        String s1 = "listen";
        String s2 = "silent";

        s1 = s1.replaceAll("\\s", "").toLowerCase();
        s2 = s2.replaceAll("\\s", "").toLowerCase();

        if (s1.length() != s2.length()) {
            System.out.println("Not an Anagram");
            return;

        }

        char[] ch1 = s1.toCharArray();
        char[] ch2 = s2.toCharArray();

        for (int i = 0; i < ch1.length - 1; i++) {
            for (int j = i + 1; j < ch2.length; j++) {
                if (ch1[i] > ch1[j]) {
                    char temp = ch1[i];
                    ch1[i] = ch1[j];
                    ch1[j] = temp;

                }

                if (ch2[i] > ch2[j]) {
                    char temp = ch2[i];
                    ch2[i] = ch2[j];
                    ch2[j] = temp;

                }

            }

        }
        boolean isAnagram = true;
        for (int i = 0; i < ch1.length; i++) {
            if (ch1[i] != ch2[i]) {
                isAnagram = false;
                break;

            }

        }

        if (isAnagram) {
            System.out.println("Anagram");
        } else {
            System.out.println("Not Anagram");
        }

    }
}
