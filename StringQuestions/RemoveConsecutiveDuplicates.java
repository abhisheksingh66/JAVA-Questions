package StringQuestions;
public class RemoveConsecutiveDuplicates {
    public static void main(String[] args) {
        String str = "aabbccddeee";
        String result = "" + str.charAt(0);

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(i - 1)) {
                result += str.charAt(i);
            }
        }

        System.out.println("After removing consecutive duplicates: " + result);
    }
}
