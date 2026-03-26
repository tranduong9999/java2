package java2.session02.Bai6;

class User {
    private String username;

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

interface UserProcessor {
    String process(User u);
}

class UserUtils {
    public static String convertToUpperCase(User u) {
        if (userValid(u)) {
            return u.getUsername().toUpperCase();
        }
        return "";
    }

    private static boolean userValid(User u) {
        return u != null && u.getUsername() != null;
    }
}

public class Main {
    public static void main(String[] args) {
        User myUser = new User("gemini_flash");

        UserProcessor processor = UserUtils::convertToUpperCase;

        String result = processor.process(myUser);

        System.out.println("Username sau khi xu ly: " + result);
    }
}