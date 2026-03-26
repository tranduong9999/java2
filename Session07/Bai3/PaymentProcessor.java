public class PaymentProcessor {
    public void executePayment(PaymentMethod method, double amount) {
        method.process(amount);
    }
}