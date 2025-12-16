package ToCharArray;

public class RotateString {
    public static void main(String[] args) {

        // If you rotate "hello" by 2,
        // you move the first 2 characters (“he”) to the end.

        // 👉 Result = "llohe"

        // So rotation = shifting characters in circular order.

        String str = "hello";
        int rotateBy = 2;

        char[] ch = str.toCharArray();
        String rotated = "";

        for (int i = rotateBy; i < ch.length; i++) {
            rotated += ch[i];
            // First loop: Add characters from index = rotateBy → end
            // rotateBy = 2

            // So it starts from index 2 ('l')

            // Adds: 'l', 'l', 'o' → "llo"
        }

        for (int i = 0; i < rotateBy; i++) {
            // Second loop: Add first rotateBy characters
            rotated += ch[i];

        }
        System.out.println("Rotated string: " + rotated);

    }
}
