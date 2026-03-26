public class CreditCardPayment implements CardPayable {
    @Override
    public void process(double amount) {
        System.out.println("Xử lý thanh toán thẻ tín dụng: " + String.format("%.0f", amount) + " - Thành công");
    }
}