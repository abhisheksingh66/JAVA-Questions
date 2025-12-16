package ToCharArray;

public class SwapCase {
    public static void main(String[] args) {
        String str = "JaVa123";
        char[] chars = str.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            if (Character.isUpperCase(chars[i])) {
                chars[i] = Character.toLowerCase(chars[i]);

            } else if (Character.isLowerCase(chars[i])) {
                chars[i] = Character.toUpperCase(chars[i]);

            }
            
        }
        System.out.println("After swap: " + new String(chars));
    }
}
