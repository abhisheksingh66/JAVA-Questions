package Split;

public class SplitRegexExample2 {
    public static void main(String[] args) {
        String str = "AbhishekAIM";

        String[] parts = str.split("(?i)[aeiou]");

        for (String p : parts) {
            System.out.println(p);
            
        }
    }
}
