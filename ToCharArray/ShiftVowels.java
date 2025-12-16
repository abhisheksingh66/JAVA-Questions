package ToCharArray;

public class ShiftVowels {
    public static void main(String[] args) {
          String str = "education";
        char[] chars = str.toCharArray();


        for(int i=0;i<chars.length;i++){
            switch (chars[i]) {
               case 'a': chars[i] = 'e'; break;
                case 'e': chars[i] = 'i'; break;
                case 'i': chars[i] = 'o'; break;
                case 'o': chars[i] = 'u'; break;
                case 'u': chars[i] = 'a'; break;
            }

        }
         System.out.println("After shifting vowels: " + new String(chars));
    }
}
