package Bai4;

import java.io.IOException;

public class QuanLyFileNguoiDung {

    public static void main(String[] args) {
        // Method A: Chot chan cuoi cung de xu ly loi
        try {
            System.out.println("Bat dau quy trinh xu ly du lieu...");
            processUserData();
            System.out.println("Luu du lieu thanh cong!");
        } catch (IOException e) {
            System.err.println("Ket thuc: Da bat va xu ly loi tai main: " + e.getMessage());
        } finally {
            System.out.println("Chuong trinh ket thuc an toan.");
        }
    }

    // Method B: Goi Method C va tiep tuc day trach nhiem bang 'throws'
    public static void processUserData() throws IOException {
        System.out.println("Dang chuan bi du lieu nguoi dung...");
        saveToFile();
    }

    // Method C: Khai bao 'throws' de canh bao rui ro ghi file
    public static void saveToFile() throws IOException {
        System.out.println("Dang ket noi den o cung...");
        
        // Gia lap tinh huong loi ghi file (vi du: o cung day hoac bi ngat ket noi)
        boolean loiHeThong = true; 
        if (loiHeThong) {
            throw new IOException("Loi ket noi o cung: Khong the ghi file!");
        }
    }
}