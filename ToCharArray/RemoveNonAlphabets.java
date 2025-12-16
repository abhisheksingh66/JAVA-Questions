package ToCharArray;

public class RemoveNonAlphabets {
    public static void main(String[] args) {
        String str = "He!!o@123";
        char[] chars = str.toCharArray();

        String result = "";
        for (char ch : chars) {
            if (Character.isLetter(ch)) {
                result += ch;
            }
        }

        System.out.println("Only letters: " + result);
    }
}
