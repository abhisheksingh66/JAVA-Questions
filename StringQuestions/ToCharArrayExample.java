package StringQuestions;
public class ToCharArrayExample {
    public static void main(String[] args) {
          String str = "Java";
          char[] ch = str.toCharArray();
          
           System.out.println("Characters in the string:");

           for (char c : ch) {
            System.out.println(c);
           }


        // toCharArray() Converts a string into a character array.
    }
}
