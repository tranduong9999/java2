package Bai6;

import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class User {
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 120) {
            throw new InvalidAgeException("Tuoi khong hop le: " + age);
        }
        this.age = age;
    }

    public void displayInfo() {
        if (this.name != null) {
            System.out.println("Nguoi dung: " + this.name.toUpperCase());
        } else {
            System.out.println("Nguoi dung: Chua thiet lap ten");
        }
        System.out.println("Tuoi: " + this.age);
    }
}

public class UserSystemRefactored {
    
    private static void logError(String message) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.err.println("[ERROR] [" + timestamp + "] " + message);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        User user = new User();

        try {
            System.out.print("Nhap ten cua ban: ");
            String inputName = scanner.nextLine();
            if (!inputName.trim().isEmpty()) {
                user.setName(inputName);
            }

            System.out.print("Nhap nam sinh: ");
            String inputYear = scanner.nextLine();
            int year = Integer.parseInt(inputYear);
            int currentYear = LocalDateTime.now().getYear();
            user.setAge(currentYear - year);

            System.out.print("Nhap so nhom muon chia: ");
            int groups = Integer.parseInt(scanner.nextLine());
            
            if (groups == 0) {
                logError("Khong the chia nhom cho 0. Mac dinh chia 1 nhom.");
            } else {
                System.out.println("Moi nhom co: " + (user.getAge() / groups) + " don vi.");
            }

            user.displayInfo();

        } catch (NumberFormatException e) {
            logError("Dinh dang so khong hop le: " + e.getMessage());
        } catch (InvalidAgeException e) {
            logError("Loi nghiep vu tuoi: " + e.getMessage());
        } finally {
            System.out.println("He thong: Dang don dep tai nguyen...");
            scanner.close();
        }
    }
}