package StringQuestions;
public class FirstUniqueChar {
    public static void main(String[] args) {

        // String str = "banana";

        // System.out.println("indexOf('a') = " + str.indexOf('a'));
        // System.out.println("lastIndexOf('a') = " + str.lastIndexOf('a'));

        String str = "aabbcde";

        System.out.println("str.indexOf('a') = " + str.indexOf('a'));
        System.out.println("str.lastIndexOf('a') = " + str.lastIndexOf('a'));

        System.out.println("str.indexOf('b') = " + str.indexOf('b'));
        System.out.println("str.lastIndexOf('b') = " + str.lastIndexOf('b'));

        System.out.println("str.indexOf('c') = " + str.indexOf('c'));
        System.out.println("str.lastIndexOf('c') = " + str.lastIndexOf('c'));

        System.out.println("str.indexOf('z') = " + str.indexOf('d'));
        System.out.println("str.lastIndexOf('z') = " + str.lastIndexOf('d'));
    }
}
