import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        OrderService service = new OrderService(new DatabaseOrderRepository(), new EmailNotification());
        List<Product> products = new ArrayList<>();
        List<Customer> customers = new ArrayList<>();

        while (true) {
            System.out.println("1. SP | 2. KH | 3. DH | 4. Xem | 5. Doanh thu | 8. Thoat");
            int c = Integer.parseInt(sc.nextLine());
            if (c == 8) break;
            
            switch (c) {
                case 1 -> {
                    products.add(new Product("SP01", "Laptop", 15000000, "Elec"));
                    System.out.println("Da them SP01");
                }
                case 2 -> {
                    customers.add(new Customer("Nguyen Van A", "a@email.com", "0123"));
                    System.out.println("Da them KH");
                }
                case 3 -> {
                    if (customers.isEmpty() || products.isEmpty()) break;
                    Order order = new Order("ORD001", customers.get(0), List.of(new OrderItem(products.get(0), 1)));
                    service.processOrder(order, new PercentageDiscount(0.1), new CreditCardPayment());
                }
                case 4 -> {
                    service.getAllOrders().forEach(o -> System.out.println(o.getId() + " - " + o.getFinalAmount()));
                }
                case 5 -> {
                    double rev = service.getAllOrders().stream().mapToDouble(Order::getFinalAmount).sum();
                    System.out.println("Tong doanh thu: " + rev);
                }
            }
        }
    }
} 