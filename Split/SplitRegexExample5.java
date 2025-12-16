package Split;

public class SplitRegexExample5 {
    public static void main(String[] args) {
         String str = "beautifulqueue";

         String[] word = str.split("[aeiou]+");

         for (String w : word) {
            if (!w.isEmpty()) {
                System.out.println(w);
                
            }
            
         }
    }
}
