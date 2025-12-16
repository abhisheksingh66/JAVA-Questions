package MasterList;

public class RemoveConsecutive {
    public static void main(String[] args) {
        String str = "aaabbcccdda";

        String result = " " + str.charAt(0);

        // This variable will store the final output string after removing consecutive duplicates.

        for (int i = 1; i < str.length(); i++) {
            if (str.charAt(i) != str.charAt(i - 1)) {
                result += str.charAt(i);

            }

        }
        System.out.println("After removing consecutive duplicates: " + result);
    }
}
