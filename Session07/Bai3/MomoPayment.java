public class MomoPayment implements EWalletPayable {
    @Override
    public void process(double amount) {
        System.out.println("Xử lý thanh toán MoMo: " + String.format("%.0f", amount) + " - Thành công");
    }
}