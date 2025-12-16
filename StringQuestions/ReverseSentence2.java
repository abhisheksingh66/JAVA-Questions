package StringQuestions;
public class ReverseSentence2 {
    public static void main(String[] args) {
        String str = "Java is fun";

        String[] words = str.split(" ");

        String result = "";

        for (int i = words.length - 1; i >= 0; i--) {
            result += words[i] + " ";

        }
        System.out.println("Original: " + str);
        System.out.println("Sentence Reversed: " + result.trim());

    }
}
