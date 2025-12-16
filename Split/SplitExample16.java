package Split;

public class SplitExample16 {
    public static void main(String[] args) {
        String csvData = "Name,Age,City\nAbhishek,24,Delhi\nRavi,22,Mumbai";

        // Split into rows
        String[] rows = csvData.split("\n");

        for (String row : rows) {
            // Split each row into columns
            String[] cols = row.split(",");
            for (String col : cols) {
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }
}
