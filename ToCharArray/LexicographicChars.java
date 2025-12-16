package ToCharArray;

public class LexicographicChars {
    public static void main(String[] args) {
        // Find lexicographically smallest and largest character

        String str = "programming";
        char[] ch = str.toCharArray();

        char min = ch[0],max = ch[0];

        for (char c : ch) {
            if (c<min) {
                min=c;
                
            }else if(c>max){
                max=c;
            }
            
        }
         System.out.println("Smallest char: " + min);
        System.out.println("Largest char: " + max);
    }
}
