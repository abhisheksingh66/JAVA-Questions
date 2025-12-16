package StringQuestions;


public class CountEvenOdd {
    public static void main(String[] args) {
        int[] arr = { 2, 5, 8, 7, 10, 3, 12 };

        int evencount = 0;
        int oddcount = 0;

        for (int num : arr) {
            if (num % 2 == 0) {
                evencount++;

            } else {
                oddcount++;
            }

        }

        System.out.println("Even numbers count: " + evencount);
        System.out.println("Odd numbers count: " + oddcount);

    }
}
