package StringQuestions;
public class SplitExample {
    public static void main(String[] args) {
        String str = "Java is fun to learn";

        String[] words = str.split(" ");

        System.out.println("Fruits are:");
        for (String w : words) {
            System.out.println(w);

        }
    }
}
