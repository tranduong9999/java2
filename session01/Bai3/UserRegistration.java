package Bai3;

class User {
    private int age;

    public void setAge(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Lỗi nghiệp vụ: Tuổi không thể âm (" + age + ")!");
        }
        this.age = age;
        System.out.println("Cập nhật tuổi thành công: " + this.age);
    }

    public int getAge() {
        return age;
    }
}

public class UserRegistration {
    public static void main(String[] args) {
        User newUser = new User();

        try {
            System.out.println("--- Thử thiết lập tuổi hợp lệ ---");
            newUser.setAge(25);

            System.out.println("\n--- Thử thiết lập tuổi âm (-5) ---");
            newUser.setAge(-5);

        } catch (IllegalArgumentException e) {
            System.err.println("Đã bắt được ngoại lệ: " + e.getMessage());
        } finally {
            System.out.println("\nHoàn tất kiểm tra dữ liệu.");
        }
    }
}