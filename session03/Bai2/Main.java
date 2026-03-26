package java2.session03.Bai2;

import java.util.List;

record User(String username, String email) {}

public class Main {
    public static void main(String[] args) {
        List<User> users = List.of(
            new User("alice", "alice@gmail.com"),
            new User("bob", "bob@yahoo.com"),
            new User("charlie", "charlie@gmail.com"),
            new User("dave", "dave@outlook.com")
        );

        users.stream()
             .filter(user -> user.email().endsWith("@gmail.com"))
             .map(User::username)
             .forEach(System.out::println);
    }
}