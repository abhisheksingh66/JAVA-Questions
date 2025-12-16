package StringQuestions;


import java.util.Arrays;

public class StringArraySort {
    public static void main(String[] args) {
        String[] words = {"banana", "apple", "cherry", "date", "grape"};

        System.out.println("Unsorted Array:");

        for (String w : words) {
            System.out.print(w + ", ");
            
        }
          Arrays.sort(words);

           System.out.println("\n\nSorted Array (Ascending Order):");
        for (String w : words) {
            System.out.print(w + " ");
        }
    }
}
