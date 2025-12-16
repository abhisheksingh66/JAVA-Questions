package StringQuestions;


public class ReverseString {
    public static void main(String[] args) {
        String original = "Automation";
        // String reversed = new StringBuilder(original).reverse().toString();
        // System.out.println(reversed);

        // Using a Loop

        String reveString = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reveString += original.charAt(i);

        }

        System.out.println("Reversed String : " + reveString);
    }
}
