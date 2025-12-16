package ToCharArray;

public class PangramCheck {
    public static void main(String[] args) {  
        
        //(A pangram contains all 26 letters at least once.)
        
        String str = "The quick brown fox jumps over a lazy dog";
        str = str.toLowerCase();
        char[] ch = str.toCharArray();

        boolean[] present = new boolean[26];

        for (char c : ch) {
            if (c >= 'a' && c <= 'z') {

                present[c - 'a'] = true;

            }

        }
        boolean allpresent = true;
        for (boolean b : present) {
            if (!b) {
                allpresent = false;
                break;

            }

        }

        System.out.println("Is pangram? " + allpresent);
    }
}
