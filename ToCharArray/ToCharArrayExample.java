package ToCharArray;

public class ToCharArrayExample {
    public static void main(String[] args) {
        String str = "hello";

        char[] chars = str.toCharArray();

        System.out.println("Characters in the string:");
        for (int i = 0; i < chars.length; i++) {
            System.out.println(chars[i]);
        }
        chars[0] = 'P';
        chars[3] = 'K';

        String newStr = new String(chars);
        System.out.println("Modified string: " + newStr);

    }
}
