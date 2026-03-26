package java2.session02.Bai3;

interface Authenticatable {
    String getPassword();

    default boolean isAuthenticated() {
        String pwd = getPassword();
        return pwd != null && !pwd.trim().isEmpty();
    }

    static String encrypt(String rawPassword) {
        if (rawPassword == null) return null;
        return "HASHED_" + rawPassword.hashCode();
    }
}

public class Main {
    public static void main(String[] args) {
        Authenticatable user = () -> "securePass123";

        if (user.isAuthenticated()) {
            String raw = user.getPassword();
            String hash = Authenticatable.encrypt(raw);
            
            System.out.println("Status: Authenticated");
            System.out.println("Raw: " + raw);
            System.out.println("Hash: " + hash);
        }

        Authenticatable guest = () -> "";
        System.out.println("Guest status: " + guest.isAuthenticated());
    }
}