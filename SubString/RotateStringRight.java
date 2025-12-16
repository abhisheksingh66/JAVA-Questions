package SubString;

public class RotateStringRight {
    public static void main(String[] args) {
        String str = "HELLO";
        int n = 2; // rotate right by 2

        // Right rotation: last n characters + remaining start part
        String rotated = str.substring(str.length() - n) + str.substring(0, str.length() - n);

        System.out.println("Original String: " + str);
        System.out.println("After Right Rotation: " + rotated);
    }
}

