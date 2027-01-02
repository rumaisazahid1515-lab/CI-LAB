
public class EmailValidator {

    public static boolean isValidEmail(String email) {

        if (email == null || email.isEmpty()) {
            return false;
        }

        String pattern =
            "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";

        return email.matches(pattern);
    }

    public static void main(String[] args) {

        System.out.println(isValidEmail("user@gmail.com"));
        System.out.println(isValidEmail("student@yahoo.com"));
        System.out.println(isValidEmail("invalid-email"));
    }
}
