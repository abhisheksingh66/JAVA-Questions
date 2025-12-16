package Split;

public class SplitExample9 {
    public static void main(String[] args) {
        String numbers = "10,20,30,40,50";

        // Split by comma
        String[] parts = numbers.split(",");

        System.out.println("Converted to integers:");
        for (String part : parts) {
            int num = Integer.parseInt(part);
            System.out.println(num);
        }
    }
}
