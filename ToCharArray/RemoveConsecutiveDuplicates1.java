package ToCharArray;

public class RemoveConsecutiveDuplicates1 {
    public static void main(String[] args) {
        String str = "aaabbcccdda";
        char[] chars = str.toCharArray();

        String result = "" + chars[0];

         for (int i = 1; i < chars.length; i++) {
            if (chars[i] != chars[i - 1]) {
                result += chars[i];
            }
        }
        System.out.println("After removing consecutive duplicates: " + result);
    }
}
