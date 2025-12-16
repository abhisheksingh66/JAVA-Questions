package Split;

public class SplitToDoubleArray {
    public static void main(String[] args) {
        String str = "12.5,45.3,78.9";

        String[] parts = str.split(",");
       double[] values = new double[parts.length];

       for(int i=0;i<parts.length;i++){
        values[i] = Double.parseDouble(parts[i]);

       }

       System.out.println("Converted to double array:");
       for (double d : values) {
        System.out.println(d);
       }
    }
}
