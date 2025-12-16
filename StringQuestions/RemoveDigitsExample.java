package StringQuestions;
public class RemoveDigitsExample {
    public static void main(String[] args) {
        String str = "a1b2c3d4";

        String result = "";

        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);

            if (!(ch>='0' && ch<='9')) {
                result+=ch;
                
            }

        }
          System.out.println("After removing digits: " + result);
    }
}


// '0' to '9' are characters, not actual numbers.
// works only for one character at a time, e.g. '1', '5', '9'.

// Each of these has its own ASCII code between 48 and 57.

// ✅ '0' → ASCII 48
// ✅ '1' → ASCII 49
// ✅ '9' → ASCII 57

// '0' to '9' represent the ASCII range for digits (48–57).

// If a character falls outside this range, it’s not a digit, so we keep it.

// The ! (NOT) operator reverses the condition — meaning, if the character is not a digit, then add it to result.