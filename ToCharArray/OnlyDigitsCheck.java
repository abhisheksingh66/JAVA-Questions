package ToCharArray;

public class OnlyDigitsCheck {
    public static void main(String[] args) {
         String str = "12345";
        char[] chars = str.toCharArray();

        boolean isOnlyDigit = true;

        for (char c : chars) {
            if (!Character.isDigit(c)) {
                isOnlyDigit = false;
                break;
                
            }
            
        }
        System.out.println("Contains only digits? " + isOnlyDigit);
    }
}
