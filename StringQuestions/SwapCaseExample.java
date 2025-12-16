package StringQuestions;
public class SwapCaseExample {
    public static void main(String[] args) {
         String str = "HeLLo WoRLd";
        String result = "";

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);

            if (ch>='A' && ch<='Z') {
                result += (char)(ch+32);
                
            }else if (ch >= 'a' && ch <= 'z') {
                result += (char)(ch - 32); // to uppercase
            } else {
                result += ch;
            }

        }
        System.out.println("Swapped case: " + result);
    }
}
