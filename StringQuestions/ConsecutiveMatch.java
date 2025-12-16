package StringQuestions;
public class ConsecutiveMatch {
    public static void main(String[] args) {
        String str = "aabccdee";

        int count =0;

        for(int i=0;i<str.length()-1;i++){
            if (str.charAt(i)==str.charAt(i+1)) {
                count++;
                
            }

        }
          System.out.println("Consecutive pairs: " + count);
    }
}
