package ToCharArray;

public class ToggleCase {
    public static void main(String[] args) {
        String str = "JaVaPro";
        char[] chars = str.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            if (Character.isUpperCase(chars[i])) {
                chars[i] = Character.toLowerCase(chars[i]);

            } else {
                chars[i] = Character.toUpperCase(chars[i]);
            }

        }
        String toggled = new String(chars);
        System.out.println("After case toggle: " + toggled);
    }
}
