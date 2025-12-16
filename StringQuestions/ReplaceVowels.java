package StringQuestions;
public class ReplaceVowels {
    public static void main(String[] args) {
         String str = "programming is fun";

         String result = "";

         for(int i =0;i<str.length();i++){
            char ch = str.charAt(i);
            if ("aeiouAEIOU".indexOf(ch)!=-1) {
                result += "*";
                
            }else{
                 result += ch;
            }

         }

        System.out.println("After replacement: " + result);

    }
}
