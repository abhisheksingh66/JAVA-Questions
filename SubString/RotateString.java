package SubString;

public class RotateString {
    public static void main(String[] args) {
        String str = "PROGRAM";
        int n = 9; // rotate left by 9 → effectively 9 % 7 = 2
        n = n % str.length();

        String rotated = str.substring(n) + str.substring(0, n);
        System.out.println("After Left Rotation: " + rotated);
    }
}

