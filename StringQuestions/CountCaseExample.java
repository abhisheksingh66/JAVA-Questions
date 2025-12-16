package StringQuestions;
public class CountCaseExample {
    public static void main(String[] args) {
        String str = "JavaProgramming";

        int upperCount = 0, lowerCount = 0;

        for (int i = 0; i < str.length() - 1; i++) {
            char ch = str.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                upperCount++;

            } else if (ch >= 'a' && ch <= 'z') {
                lowerCount++;
            }

        }
        System.out.println("Uppercase letters: " + upperCount);
        System.out.println("Lowercase letters: " + lowerCount);
    }
}
