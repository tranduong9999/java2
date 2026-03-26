public interface PaymentMethod {
    String getName();
    void processPayment(double amount);
}

class CreditCardPayment implements PaymentMethod {
    public String getName() { return "The tin dung"; }
    public void processPayment(double amount) {}
}