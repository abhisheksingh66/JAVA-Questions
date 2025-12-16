package Split;

public class SplitExample {
    public static void main(String[] args) {
         String sentence = "Java is fun to learn";

         String[] words = sentence.split(" ");
         for (String w : words) {
            System.out.println(w);
            
         }
    }
}
