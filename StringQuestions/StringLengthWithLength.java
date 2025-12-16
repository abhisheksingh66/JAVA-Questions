package StringQuestions;
public class StringLengthWithLength {
    public static void main(String[] args) {
        String str = "java is hot";

        int count = 0;

        for (char ch : str.toCharArray()) {
            // Converts entire string into an array and counts each element.
            count++;

        }
        System.out.println("Length of string: " + count);

    }
}
