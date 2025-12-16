package ToCharArray;

public class AlternateCharacters {
    public static void main(String[] args) {
        String str = "programming";
        char[] chars = str.toCharArray();

        System.out.print("Alternate characters: ");
        for (int i = 0; i < chars.length; i += 2) {
            System.out.print(chars[i]);
        }
    }
}
