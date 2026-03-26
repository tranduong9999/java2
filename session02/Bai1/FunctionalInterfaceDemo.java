package java2.session02.Bai1;

import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

class User {
    String username;
    String role;

    User(String username, String role) {
        this.username = username;
        this.role = role;
    }
}

public class FunctionalInterfaceDemo {
    public static void main(String[] args) {
        User user = new User("gemini_user", "ADMIN");

        Predicate<User> isAdmin = u -> "ADMIN".equals(u.role);
        System.out.println("Is Admin: " + isAdmin.test(user));

        Function<User, String> getUsername = u -> u.username;
        System.out.println("Username: " + getUsername.apply(user));

        Consumer<User> printUser = u -> System.out.println("Log: User " + u.username + " (" + u.role + ")");
        printUser.accept(user);

        Supplier<User> defaultUser = () -> new User("guest", "USER");
        User guest = defaultUser.get();
        System.out.println("Default User: " + guest.username);
    }
}