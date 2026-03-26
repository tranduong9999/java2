package java2.session03.Bai3;

import java.util.List;
import java.util.Optional;

record User(String username, String email) {}

class UserRepository {
    private List<User> users = List.of(
        new User("alice", "alice@gmail.com"),
        new User("bob", "bob@yahoo.com"),
        new User("charlie", "charlie@gmail.com")
    );

    public Optional<User> findUserByUsername(String username) {
        return users.stream()
                    .filter(u -> u.username().equalsIgnoreCase(username))
                    .findFirst();
    }
}

public class Main {
    public static void main(String[] args) {
        UserRepository repo = new UserRepository();

        String target = "alice";
        Optional<User> foundUser = repo.findUserByUsername(target);

        String displayName = foundUser.map(User::username).orElse("Guest");
        
        if (!displayName.equals("Guest")) {
            System.out.println("Welcome " + displayName);
        } else {
            System.out.println("Guest login");
        }

        repo.findUserByUsername("stranger").ifPresentOrElse(
            u -> System.out.println("Welcome " + u.username()),
            () -> System.out.println("Guest login")
        );
    }
}