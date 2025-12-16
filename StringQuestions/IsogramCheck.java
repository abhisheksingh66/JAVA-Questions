package StringQuestions;
public class IsogramCheck {
    public static void main(String[] args) {
        String str = "Machine";
        str = str.toLowerCase();

        boolean isIsogram = true;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (str.indexOf(ch) != str.lastIndexOf(ch)) {
                isIsogram = false;
                break;

            }

        }
        if (isIsogram)
            System.out.println("It's an Isogram");
        else
            System.out.println("Not an Isogram");
    }
}
