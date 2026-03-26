public class CODPayment implements CODPayable {
    @Override
    public void process(double amount) {
        System.out.println("Xử lý thanh toán COD: " + String.format("%.0f", amount) + " - Thành công");
    }
}