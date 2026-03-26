package Bai5;

class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class User {
    private int age;

    public void setAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 120) {
            throw new InvalidAgeException("Loi nghiep vu: Tuoi " + age + " khong hop le (0-120)!");
        }
        this.age = age;
        System.out.println("Cap nhat tuoi thanh cong: " + this.age);
    }

    public int getAge() {
        return age;
    }
}

public class QuanLyNguoiDungCustom {
    public static void main(String[] args) {
        User user = new User();

        try {
            System.out.println("--- Kiem tra voi tuoi hop le ---");
            user.setAge(20);

            System.out.println("\n--- Kiem tra voi tuoi khong hop le ---");
            user.setAge(150); 

        } catch (InvalidAgeException e) {
            System.err.println("He thong ghi nhan loi: " + e.getMessage());
        } finally {
            System.out.println("------------------------------------");
            System.out.println("Ket thuc chuong trinh quan ly.");
        }
    }
}