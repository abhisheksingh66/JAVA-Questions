package StringQuestions;
public class EvenOddChars {
    public static void main(String[] args) {
          String str = "Programming";

           System.out.print("Even index characters: ");
           for(int i=0;i<str.length();i+=2){
               System.out.print(str.charAt(i) + " ");

           }


           
           System.out.print("\nOdd index characters: ");
           for(int i=1;i<str.length();i+=2){
               System.out.print(str.charAt(i) + " ");

           }
    }
}
