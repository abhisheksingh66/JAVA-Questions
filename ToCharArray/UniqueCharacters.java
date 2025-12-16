package ToCharArray;

public class UniqueCharacters {
    public static void main(String[] args) {
         String str = "abcdefg";
         char[] ch = str.toCharArray();

         boolean isUnique = true;

         for(int i=0;i<ch.length;i++){
            for(int j=i+1;j<ch.length;j++){
                if (ch[i]==ch[j]) {
                    isUnique=false;
                    break;
                    
                }

            }
            if (!isUnique) {
                break;
                
            }

         }
         System.out.println("All unique? " + isUnique);
    }
}
