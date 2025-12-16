package StringQuestions;
public class Replacecertaincharacters {
    public static void main(String[] args) {
        String str = "hello";
        // String[] chars = str.split("");
        char[] chars = str.toCharArray();

        for(int i=0;i<chars.length;i++){
            if (chars[i]=='l') {
                chars[i]='*';
            }

            //  if (chars[i].equals("l")) {
            //     chars[i] = "*";
            // }
        }
          System.out.println(chars);
    }
}
