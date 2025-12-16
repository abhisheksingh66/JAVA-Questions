package StringQuestions;
public class RemoveVowels {
    public static void main(String[] args) {
        String str = "Beautiful Day";

        String result = "";

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if ("aeiouAEIOU".indexOf(ch)==-1) {
                // “If this character is NOT a vowel”
                result += ch;
                
            }

        }
         System.out.println("After removing vowels: " + result);
    }
}
