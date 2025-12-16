package StringQuestions;
public class UniqueCharacters {
    public static void main(String[] args) {
        String str = "abcdaefa";

        boolean isUnique=true;

        for(int i=0;i<str.length();i++){
               char ch = str.charAt(i);
            if (str.indexOf(ch)!=str.lastIndexOf(ch)) {
                isUnique = false;
                break;

            }

        }
         if (isUnique)
            System.out.println("All characters are unique!");
        else
            System.out.println("Duplicate characters found.");
    }

    
}
