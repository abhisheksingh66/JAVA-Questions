package MasterList;

import java.util.*;

public class GroupAnagrams {
    public static void main(String[] args) {
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};

        Map<String, List<String>> map = new HashMap<>();

        for (String word : words) {
            // Convert each word to a char array, sort it, and use it as a key
            char[] chars = word.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars);

            // Add the word to the list corresponding to this sorted key
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(word);
        }

        // Print the grouped anagrams
        System.out.println("Grouped Anagrams:");
        for (List<String> group : map.values()) {
            System.out.println(group);
        }
    }
}

