import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Product sp01 = new Product("SP01", "Laptop", 15000000);
        Product sp02 = new Product("SP02", "Chuột", 300000);
        System.out.println("Đã thêm sản phẩm SP01, SP02");

        Customer customer = new Customer("Nguyễn Văn A", "a@example.com");
        System.out.println("Đã thêm khách hàng");

        Map<Product, Integer> items = new HashMap<>();
        items.put(sp01, 1);
        items.put(sp02, 2);
        
        Order order = new Order("ORD001", customer, items);
        System.out.println("Đơn hàng ORD001 được tạo");

        OrderCalculator calculator = new OrderCalculator();
        double total = calculator.calculateTotal(order);
        System.out.println("Tổng tiền: " + String.format("%.0f", total));

        OrderRepository repository = new OrderRepository();
        repository.save(order);

        EmailService emailService = new EmailService();
        emailService.sendConfirmation(order);
    }
}