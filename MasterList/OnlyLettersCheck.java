package MasterList;

public class OnlyLettersCheck {
    public static void main(String[] args) {
        String str = "HelloWorld";
        char[] ch = str.toCharArray();

        boolean isOnlyLetter = true;

        for (char c : ch) {
            if (!Character.isLetter(c)) { // if any char is not a letter
                isOnlyLetter = false;
                break; // no need to check further
            }

        }
        if (isOnlyLetter)
            System.out.println("String contains only letters.");
        else
            System.out.println("String contains non-letter characters.");
    }
}
