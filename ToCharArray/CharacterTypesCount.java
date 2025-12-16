package ToCharArray;

public class CharacterTypesCount {
    public static void main(String[] args) {
        String str = "Hello123@World!";

        char[] ch = str.toCharArray();

        int upper = 0, lower = 0, digits = 0, special = 0;

        for (char c : ch) {
            if (Character.isUpperCase(c)) {
                lower++;
            } else if (Character.isDigit(c)) {
                digits++;

            } else if (Character.isLowerCase(c)) {
                lower++;
            } else {
                special++;
            }
            System.out.println("Uppercase letters: " + upper);
            System.out.println("Lowercase letters: " + lower);
            System.out.println("Digits: " + digits);
            System.out.println("Special characters: " + special);
        }
    }
}
