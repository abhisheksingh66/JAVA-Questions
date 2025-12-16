package MasterList;

public class RemoveDuplicatesUsingIndexOf {
    public static void main(String[] args) {
        String str = "aaabbcccdda";
        String result = " ";

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (result.indexOf(ch) == -1) {
                result += ch;

            }

        }
        System.out.println("Original: " + str);
        System.out.println("After removing all duplicates: " + result);
    }
}
