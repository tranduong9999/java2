public class Main {
    public static void main(String[] args) {
        PaymentProcessor processor = new PaymentProcessor();

        PaymentMethod cod = new CODPayment();
        processor.executePayment(cod, 500000);

        PaymentMethod creditCard = new CreditCardPayment();
        processor.executePayment(creditCard, 1000000);

        PaymentMethod momo = new MomoPayment();
        processor.executePayment(momo, 750000);

        System.out.println("\n--- Kiểm tra LSP ---");
        PaymentMethod testLSP = new CreditCardPayment();
        processor.executePayment(testLSP, 200000);
        
        testLSP = new MomoPayment();
        processor.executePayment(testLSP, 200000);
    }
}