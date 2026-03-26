package Bai1;

import java.time.Year;
import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        try {
            System.out.print("Chào mừng! Vui lòng nhập năm sinh của bạn: ");
            String input = scanner.nextLine();

            int namSinh = Integer.parseInt(input);
            
            int namHienTai = Year.now().getValue();
            int tuoi = namHienTai - namSinh;

            if (tuoi < 0) {
                System.out.println("Có vẻ bạn đến từ tương lai Năm sinh không hợp lệ.");
            } else {
                System.out.println("Đăng ký thành công! Tuổi của bạn là: " + tuoi);
            }

        } catch (NumberFormatException e) {
            System.out.println("Lỗi: Dữ liệu nhập vào không phải là số hợp lệ. Vui lòng thử lại với định dạng số (VD: 2000).");
            
        } finally {
            System.out.println("Thực hiện dọn dẹp tài nguyên trong finally...");
            scanner.close();
        }
    }
}