package StringQuestions;
public class StringAnalyzer {
    public static void main(String[] args) {
        String str = "Hello 123 @Java!";
        int letters = 0, digits = 0, spaces = 0, specials = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isLetter(ch)) {
                letters++;

            } else if (Character.isDigit(ch)) {
                digits++;

            } else if (Character.isWhitespace(ch)) {
                spaces++;

            } else {
                specials++;
            }
        }
            System.out.println("Letters: " + letters);
            System.out.println("Digits: " + digits);
            System.out.println("Spaces: " + spaces);
            System.out.println("Special Characters: " + specials);

    }
}
