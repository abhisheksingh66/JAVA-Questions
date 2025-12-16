package StringQuestions;
public class ReverseSentenceWithoutSplit {
    public static void main(String[] args) {
        String str = "Java is fun";
        String reversed = "";
        String word = "";

        for (int i = str.length()-1; i >= 0; i--) {
            char ch = str.charAt(i);
            if (ch != ' ') {
                word = ch + word;

            } else {
                reversed += word + " ";
                word = ""; // reset for next word
            }

        }
        reversed += word;

        System.out.println("Reversed sentence: " + reversed.trim());
    }
}
