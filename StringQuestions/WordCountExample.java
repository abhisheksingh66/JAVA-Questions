package StringQuestions;
public class WordCountExample {
    public static void main(String[] args) {
        String str = "Java is fun to learn";

        String[] words = str.split(" ");
        System.out.println("Number of words: " + words.length);

        // int count = 0;

        // for (String w : words) {
        // System.out.println(w);
        // count++;
        // }
        // System.out.println("Total number of words: " + count);
    }
}
