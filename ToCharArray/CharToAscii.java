package ToCharArray;

public class CharToAscii {
    public static void main(String[] args) {
        String str = "ABC";
        char[] chars = str.toCharArray();

        String result = "";

        for (char c : chars) {

            result += (int) c + " ";
        }
        System.out.println("ASCII values: " + result.trim());
    }
}
