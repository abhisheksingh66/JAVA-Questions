package Split;

public class SplitRegexExample1 {
    public static void main(String[] args) {
            String str = "education";

            String[] parts = str.split("[aeiou]");

            for (String p : parts) {
                System.out.println(p);
                
            }

    }
}
