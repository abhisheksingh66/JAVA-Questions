package ToCharArray;

public class AlphabetPosition {
    public static void main(String[] args) {
        String str = "abcXYZ";
        char[] chars = str.toCharArray();

        for (char ch : chars) {
            if (Character.isLetter(ch)) {
                int pos = Character.toLowerCase(ch) - 'a' + 1;
                System.out.println(ch + " → " + pos);
            }
        }
    }
}
