package ToCharArray;

public class CapitalizeWords {
    public static void main(String[] args) {
         String str = "java is powerful";
        char[] chars = str.toCharArray();
        
        for(int i=0;i<chars.length;i++){
            if (i==0 || chars[i-1] == ' ') {
              chars[i] =  Character.toUpperCase(chars[i]);
            }

        }
         System.out.println("Capitalized: " + new String(chars));
    }
}
