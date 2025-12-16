package Split;

public class SplitToIntArray {
    public static void main(String[] args) {
        String str = "1,2,3,4,5";

        String[] parts = str.split(",");

        int[] numbers = new int[parts.length];

        for (int i=0;i<parts.length;i++) {
            numbers[i]= Integer.parseInt(parts[i]);
        }

        System.out.println("Converted to integer array:");
        for (int num : numbers) {
            System.out.print(" " + num);
        }
    }
}
