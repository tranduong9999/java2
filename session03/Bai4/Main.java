package java2.session03.Bai4;

import java.util.*;
import java.util.stream.Collectors;

record User(String username, String email) {}

public class Main {
    public static void main(String[] args) {
        List<User> users = List.of(
            new User("alice", "alice@gmail.com"),
            new User("bob", "bob@yahoo.com"),
            new User("alice", "alice_new@gmail.com"),
            new User("charlie", "charlie@gmail.com"),
            new User("bob", "bob_updated@yahoo.com")
        );

        // Cach 1: Dung Collectors.toMap (Linh hoat nhat)
        Collection<User> distinctUsers = users.stream()
            .collect(Collectors.toMap(
                User::username, 
                u -> u, 
                (u1, u2) -> u1
            ))
            .values();

        System.out.println("Danh sach khong trung lap (ToMap):");
        distinctUsers.forEach(System.out::println);

        // Cach 2: Dung TreeSet voi Comparator (Ngan gon hon cho viec loc trung)
        List<User> distinctList = users.stream()
            .collect(Collectors.collectingAndThen(
                Collectors.toCollection(() -> new TreeSet<>(Comparator.comparing(User::username))),
                ArrayList::new
            ));

        System.out.println("\nDanh sach khong trung lap (TreeSet):");
        distinctList.forEach(System.out::println);
    }
}