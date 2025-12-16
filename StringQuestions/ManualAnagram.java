package StringQuestions;
public class ManualAnagram {
    public static void main(String[] args) {
          String str1 = "triangle";
        String str2 = "integral";

        str1 = str1.replaceAll("\\s", "").toLowerCase();
        str2 = str2.replaceAll("\\s", "").toLowerCase();

        boolean[] visited = new boolean[str2.length()];
        boolean isAnagram = true;

        for(int i=0;i<str1.length();i++){
            char ch = str1.charAt(i);
            boolean found = false;

            for(int j =0;j<str2.length();j++){
                if (ch==str2.charAt(j) && !visited[j]) {
                    visited[j]=true;
                    found=true;
                    break;
                    
                }

            }
            if (!found) {
                isAnagram = false;
                break;
                
            }

        }
         if (isAnagram)
            System.out.println(str1 + " and " + str2 + " are anagrams.");
        else
            System.out.println(str1 + " and " + str2 + " are not anagrams.");
    }
}
