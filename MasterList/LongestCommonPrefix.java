package MasterList;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        String[] words = { "flower", "flow", "flight" };

        String prefix = longestCommonPrefix(words);
        System.out.println("Longest Common Prefix: " + prefix);
    }

    static String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0)
            return "";

        // Start with the first word as prefix
        String prefix = strs[0];

        // Compare with each subsequent word
        for (int i = 1; i < strs.length; i++) {
            while (strs[i].indexOf(prefix) != 0) {
                // Reduce the prefix until it matches
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty())
                    return "";
            }
        }
        return prefix;
    }
}
