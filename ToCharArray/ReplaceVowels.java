package ToCharArray;

public class ReplaceVowels {
    public static void main(String[] args) {
        String str = "education";
        char[] chars = str.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            if ("aeiouAEIOU".indexOf(chars[i]) != -1) {
                chars[i] = (char)(chars[i] + 1);
            }
        }

        System.out.println("After replacement: " + new String(chars));
    }
}

