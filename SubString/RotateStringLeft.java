package SubString;

public class RotateStringLeft {
    public static void main(String[] args) {
        String str = "HELLO";
        int n = 2; // rotate left by 2

        // Left rotation: substring from n to end + substring from start to n
        String rotated = str.substring(n) + str.substring(0, n);

        System.out.println("Original String: " + str);
        System.out.println("After Left Rotation: " + rotated);
    }
}

