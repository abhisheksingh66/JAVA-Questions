package StringQuestions;
public class PangramCheck {
    public static void main(String[] args) {
        String str = "The quick brown fox jumps over a lazy dog";
        str = str.toLowerCase();

        boolean[] present = new boolean[26];

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                present[ch - 'a'] = true;

            }

        }

        boolean panagram = true;
        for (boolean b : present) {
            if (!b) {
                panagram = false;
                break;

            }
        }

        if (panagram) {
            System.out.println("It's a Pangram");
        } else {
            System.out.println("Not a Pangram");
        }

    }
}
