package ToCharArray;

public class AsciiPattern {
    public static void main(String[] args) {
        String str = "JAVA";
        char[] chars = str.toCharArray();

        for (char ch : chars) {
            for (int i = 0; i < (int)ch; i += 20) {
                System.out.print("*");
            }
            System.out.println(" (" + ch + " = " + (int)ch + ")");
        }
    }
}


// “Start from i = 0, and go up to < ASCII value of ch, increasing by 20 each
// time.”

// Every time the loop runs, we print one "*".

// So the number of * printed depends on how many times 20 fits into the ASCII
// value.

// 🔹 3️⃣ Why use “+20”?

// It’s just a scaling factor — a way to keep the number of stars manageable.

// for 'A' (65), you’d print 65 stars! ⭐⭐⭐⭐⭐⭐⭐⭐⭐⭐
// That’s too long.

// By increasing i by 20 each time, we reduce the total number of stars —
// roughly:

// (int)ch → ASCII value of the character

// i += 20 → print 1 star for every 20 units in ASCII value

// This makes the output shorter and easier to read