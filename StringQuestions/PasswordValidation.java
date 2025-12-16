package StringQuestions;
public class PasswordValidation {
    public static void main(String[] args) {
        String password = "Abhishek@123";
        boolean hasUpper = false, hasDigit = false, hasSpecial = false;

        for (int i = 0; i < password.length(); i++) {
            char ch = password.charAt(i);

            if (Character.isUpperCase(ch)) hasUpper = true;
            if (Character.isDigit(ch)) hasDigit = true;
            if (!Character.isLetterOrDigit(ch)) hasSpecial = true;
        }

        if (hasUpper && hasDigit && hasSpecial) {
            System.out.println(" Strong password!");
        } else {
            System.out.println(" Weak password!");
        }
    }
}
