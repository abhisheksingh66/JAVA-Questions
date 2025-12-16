package Split;

public class SplitExample2 {
    public static void main(String[] args) {
             String str = "apple,banana,grape,orange";

             String[] fruits = str.split(",");

             for (String f : fruits) {
                System.out.println(f);
                
             }
    }
}
