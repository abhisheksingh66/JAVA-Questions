package StringQuestions;
public class AsciiValues {
    public static void main(String[] args) {
                String str = "Java";

                for(int i=0;i<str.length();i++){
                    char ch = str.charAt(i);
                    int ascii =(int) ch;
                    System.out.println(ch + " > " + ascii);

                }
    }
}
