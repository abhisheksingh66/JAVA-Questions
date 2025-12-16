package ToCharArray;

public class CaesarCipher {
    public static void main(String[] args) {
        String str = "xyz";
        char[] ch = str.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            if (Character.isLetter(ch[i])) {
                int base = Character.isUpperCase(ch[i]) ? 'A' : 'a';

                // This sets the starting ASCII value:
                // If uppercase → 'A' (65)
                // If lowercase → 'a' (97)
                // Since "xyz" is lowercase,
                // base = 'a' = 97

                ch[i] = (char) ((ch[i] - base + 3) % 26 + base);

                // chars[i] = (char) ((chars[i] - base - 3 + 26) % 26 + base);

                // chars[i] = (char) ('a' + (chars[i] - 'a' + 2) % 26);
            }

        }
        System.out.println("Encrypted: " + new String(ch));

    }
}
