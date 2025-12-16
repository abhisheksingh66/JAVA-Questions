package Split;

public class SplitExample19 {
    public static void main(String[] args) {
        String data = "name=Abhishek;age=24;city=Delhi";

        // Split by semicolon
        String[] pairs = data.split(";");

        for (String pair : pairs) {
            String[] kv = pair.split("=");
            System.out.println(kv[0] + " -> " + kv[1]);
        }
    }
}

