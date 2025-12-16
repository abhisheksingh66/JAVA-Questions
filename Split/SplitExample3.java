package Split;

public class SplitExample3 {
    public static void main(String[] args) {
        String word = "hello";

        String[] letters = word.split("");

        for (String l : letters) {
            System.out.println(l);
            
        }
    }
}
