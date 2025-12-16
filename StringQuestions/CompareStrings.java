package StringQuestions;
public class CompareStrings {
    public static void main(String[] args) {
        String str1 = "Hello";
        String str2 = "Hello";

        // A boolean flag variable is set to true.
        // We assume the strings are equal until proven otherwise.

        boolean isEqual = true;

        if (str1.length() != str2.length()) {
            // Before comparing character by character,
            // we first check if both strings have the same length.
            // If their lengths are different, they cannot be equal → set isEqual = false.
            isEqual = false;

        }else{
            // If lengths are same, we go inside this block to compare each character.
            // A for loop goes through each character position of the strings.
            for(int i=0;i<str1.length();i++){

           // Compares the characters at the same index in both strings.
          // str1.charAt(i) → character from first string
         // str2.charAt(i) → character from second string
                 if (str1.length()!=str2.length()) {
                    isEqual=false;
                    break;
                    
                 }
            }
        }

         if (isEqual)
            System.out.println("Strings are equal");
        else
            System.out.println("Strings are NOT equal");



    }
}
