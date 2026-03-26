package java2.session02.Bai2;

@FunctionalInterface
interface PasswordValidator {
    boolean isValid(String password);
}

public class Main {
    public static void main(String[] args) {
        PasswordValidator oldValidator = new PasswordValidator() {
            @Override
            public boolean isValid(String password) {
                return password.length() >= 8;
            }
        };

        PasswordValidator validator = password -> password.length() >= 8;

        String pass1 = "12345";
        String pass2 = "admin123";

        System.out.println("Mat khau '" + pass1 + "' hop le: " + validator.isValid(pass1));
        System.out.println("Mat khau '" + pass2 + "' hop le: " + validator.isValid(pass2));
    }
}