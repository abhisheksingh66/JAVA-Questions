package StringQuestions;
// public class Replacecertaincharacters1 {
//     public static void main(String[] args) {
//          String str = "hello";

//          char[] ch = str.toCharArray();

//          for(int i=0;i<str.length();i++){
            
//             if (str.charAt(i)=='l') {
//                 ch[i]='*';
//             }

//          }
//          System.out.println(ch);
//     }
// }




public class Replacecertaincharacters1 {
    public static void main(String[] args) {
        String str = "hello";
        String result = "";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == 'l') {
                result += '*';
            } else {
                result += ch;
            }
        }

        System.out.println(result); // Output: he**o
    }
}
