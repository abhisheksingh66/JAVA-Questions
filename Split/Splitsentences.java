package Split;

public class Splitsentences {
    public static void main(String[] args) {
        String paragraph = "Java is powerful. It is platform independent! Let's learn it?";

        String[] str = paragraph.split("[.!?]");

        for (String s : str) {
            if (!s.trim().isEmpty()) {
                System.out.println(s);

            }

        }

    }
}
