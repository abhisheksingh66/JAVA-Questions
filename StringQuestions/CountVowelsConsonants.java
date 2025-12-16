package StringQuestions;
public class CountVowelsConsonants {
    public static void main(String[] args) {
        String str = "Hello Java";

        str = str.toLowerCase();// convert to lowercase for simplicity

        // We use two integer variables to keep count of:
        int vowels = 0, consonants = 0;

        for (char ch : str.toCharArray()) {
            // is a method of the String class that converts a string into a character array
            // (char[]).
            if (ch >= 'a' && ch <= 'z') {
                if ("aeiou".indexOf(ch) != -1) {
                    vowels++;
                }
                consonants++;

            }

        }
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);

    }
}
