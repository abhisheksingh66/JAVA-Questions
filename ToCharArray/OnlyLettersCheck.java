package ToCharArray;

public class OnlyLettersCheck {
    public static void main(String[] args) {
         String str = "JavaCode";
        char[] chars = str.toCharArray();

        boolean isLetter = true;

        for (char c : chars) {
            if (!Character.isLetter(c)) {
                isLetter=false;
                break;
                
            }
            
        }
        if (isLetter) {
               System.out.println("String contains only letters.");
        }else{
            System.out.println("String contains other characters too.");
        }
    }
}
