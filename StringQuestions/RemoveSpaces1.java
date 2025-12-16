package StringQuestions;
public class RemoveSpaces1 {
    public static void main(String[] args) {
        String str = "Java is awesome";


        String result = "";

        for(int i=0;i<str.length();i++){
    
            if (str.charAt(i)!=' ') {
                result += str.charAt(i);
            }

        }
             System.out.println("After removing spaces: " + result);
    }
}
