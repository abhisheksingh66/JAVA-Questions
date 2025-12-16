package MasterList;

public class StringRotationCheck {
    public static void main(String[] args) {
        String str1 = "ABCD";
        String str2 = "CDAB";

        // ✅ Check if both strings have the same length and are not empty
        if (str1.length() == str2.length() && (str1 + str1).contains(str2)) {
            System.out.println("Strings are rotations of each other.");
        } else {
            System.out.println("Strings are NOT rotations of each other.");
        }
    }
}

