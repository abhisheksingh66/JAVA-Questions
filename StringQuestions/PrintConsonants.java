package StringQuestions;
public class PrintConsonants {
    public static void main(String[] args) {
          String str = "education";

        //   int count = 0;

          for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if ("aeiouAEIOU".indexOf(ch)==-1 && Character.isLetter(ch)) {
                System.out.print(ch + " ");
            }

          }
    }
}
