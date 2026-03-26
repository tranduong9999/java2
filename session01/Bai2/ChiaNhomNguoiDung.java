package Bai2;

import java.util.Scanner;

public class ChiaNhomNguoiDung {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Nhập tổng số người dùng hệ thống: ");
            int tongSoNguoi = Integer.parseInt(scanner.nextLine());

            System.out.print("Bạn muốn chia thành bao nhiêu nhóm? ");
            int soNhom = Integer.parseInt(scanner.nextLine());

            int soNguoiMoiNhom = tongSoNguoi / soNhom;

            System.out.println("=> Kết quả: Mỗi nhóm sẽ có " + soNguoiMoiNhom + " người.");

        } catch (NumberFormatException e) {
            System.err.println("Lỗi: Vui lòng chỉ nhập số nguyên!");

        } catch (ArithmeticException e) {
            System.err.println("Lỗi toán học: Không thể chia nhóm cho 0!");
            System.err.println("Chi tiết thông báo hệ thống: " + e.getMessage());

        } finally {
            System.out.println("------------------------------------------");
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
            scanner.close();
        }
    }
} {
    
}
