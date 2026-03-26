package java2.session03.Bai5;

import java.util.List;
import java.util.Comparator;

record User(String username) {}

public class Main {
    public static void main(String[] args) {
        List<User> users = List.of(
            new User("alexander"),
            new User("bob"),
            new User("charlotte"),
            new User("dan"),
            new User("benjamin"),
            new User("eva"),
            new User("maximillian")
        );

        System.out.println("Top 3 nguoi dung co username dai nhat:");

        users.stream()
             .sorted(Comparator.comparingInt((User u) -> u.username().length()).reversed())
             .limit(3)
             .forEach(u -> System.out.println(u.username() + " (" + u.username().length() + " ky tu)"));
    }
}