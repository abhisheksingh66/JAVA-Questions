package StringQuestions;
public class CountWordsManual {
    public static void main(String[] args) {
        String str = "Java is super fun";

        int count = 0;
        boolean insideWord = false;

        for(int i=0;i<str.length();i++){
            if (str.charAt(i)!=' ' && !insideWord) {
                insideWord=true;
                count++;
            }else if(str.charAt(i)==' '){
                insideWord = false;

            }

        }
         System.out.println("Word count: " + count);
    }
}
