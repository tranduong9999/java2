public class InvoiceGenerator {
    public void generate(Order order, double discountAmount) {
        System.out.println("=== HOA DON ===");
        System.out.println("Khach: " + order.getCustomer().getName());
        for (OrderItem item : order.getItems()) {
            System.out.println(item.getProduct().getName() + " - " + item.getQuantity() + " - " + item.getAmount());
        }
        System.out.println("Tong: " + order.getTotalAmount());
        System.out.println("Giam: " + discountAmount);
        System.out.println("Thanh toan: " + order.getFinalAmount());
    }
}