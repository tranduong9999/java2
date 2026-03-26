import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

class User {
    private String username;

    public User() {
        this.username = "Guest";
    }

    public User(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

public class MethodReferenceDemo {
    public static void main(String[] args) {
        Supplier<User> userSupplier = User::new;
        User newUser = userSupplier.get();

        Function<User, String> getUsernameFunc = User::getUsername;
        System.out.println("Username tu Supplier: " + getUsernameFunc.apply(newUser));

        List<String> names = new ArrayList<>();
        names.add("Admin");
        names.add("Editor");
        names.add("Customer");

        System.out.println("Danh sach ten:");
        names.forEach(System.out::println);
    }
}