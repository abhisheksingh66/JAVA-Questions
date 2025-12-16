package StringQuestions;

public class IndexOfExample {

    public static void main(String[] args) {
        String str = "programming";
        int index1 = str.indexOf('g');

        int index2 = str.indexOf("ram");    

        
        System.out.println("Index of 'g': " + index1);
        System.out.println("Index of 'ram': " + index2);

        // indexOf() Returns the index (position) of a given character or substring.
        
    }
}