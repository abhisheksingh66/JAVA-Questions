package ToCharArray;

public class AsciiSum {
    public static void main(String[] args) {
        String str = "abc";
        char[] ch = str.toCharArray();
        int sum =0;

        

        for (char c : ch) {
             sum += (int) c;
            
        }
         System.out.println("Sum of ASCII values: " + sum);
    }
}
