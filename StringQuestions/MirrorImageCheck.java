package StringQuestions;
public class MirrorImageCheck {
    public static void main(String[] args) {
        String str1 = "abc";
        String str2 = "cba";
        boolean mirror = true;

        if (str1.length() != str2.length()) {
            mirror = false;

        } else {
            for (int i = 0; i < str1.length(); i++) {

                if (str1.charAt(i) != str2.charAt(str2.length() - 1 - i)) {
                    mirror = false;
                    break;
                }

            }
        }
        if (mirror)
            System.out.println("Strings are Mirror Images");
        else
            System.out.println("Not Mirror Images");
    }
}
