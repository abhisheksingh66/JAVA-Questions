package Split;

public class SplitMixedData {
    public static void main(String[] args) {
         String data = "Abhishek-24,Ravi-22,Anita-25";

         String[] people = data.split(",");

         for (String p : people) {
            String[] parts = p.split("-");
            String name = parts[0];
            int age = Integer.parseInt(parts[1]);

            
             System.out.println("Name: " + name + ", Age: " + age);
         }
    }
}
