package StringQuestions;


public class ReverseEachWord {
    public static void main(String[] args) {
        String str = "Hello World Java";

        String[] words = str.split(" ");
        String result = "";

        for (String w : words) {
            String reversedWord = "";
            for (int i = w.length() - 1; i >= 0; i--) {
                reversedWord += w.charAt(i);
            }
            result += reversedWord + " ";
        }

        System.out.println("Original: " + str);
        System.out.println("Reversed Words: " + result.trim());

    }
}
