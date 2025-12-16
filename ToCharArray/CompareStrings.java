package ToCharArray;

public class CompareStrings {
    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "hello";

        char[] a1 = s1.toCharArray();
        char[] a2 = s2.toCharArray();

        boolean isEqual = true;

        if (a1.length == a2.length) {
            for (int i = 0; i < a1.length; i++) {
                if (a1[i] != a1[i]) {
                     isEqual =false;
                     break;
                }

            }

        }else{
            isEqual = false;
        }
         System.out.println("Strings are equal? " + isEqual);
    }
}
