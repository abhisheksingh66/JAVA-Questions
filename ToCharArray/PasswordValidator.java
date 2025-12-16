package ToCharArray;

public class PasswordValidator {
    public static void main(String[] args) {
        String password = "Abc@1234";
        char[] ch = password.toCharArray();
        boolean upper = false, lower = false, digit = false, special = false;

        for (char c : ch) {
            if (Character.isUpperCase(c)) {
                upper = true;

            } else if (Character.isLowerCase(c)) {
                lower = true;

            } else if (Character.isDigit(c)) {
                digit = true;

            } else {
                special = true;
            }

        }

        if (upper && lower && digit && special && password.length() >= 8) {
            System.out.println("Strong password");

        } else {
            System.out.println("Weak password");
        }

    }
}
