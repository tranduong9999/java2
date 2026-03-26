import java.util.List;

public class OrderService {
    private OrderRepository repository;
    private NotificationService notification;

    public OrderService(OrderRepository repository, NotificationService notification) {
        this.repository = repository;
        this.notification = notification;
    }

    public void processOrder(Order order, DiscountStrategy discount, PaymentMethod payment) {
        double discountAmount = discount.applyDiscount(order.getTotalAmount());
        order.setFinalAmount(order.getTotalAmount() - discountAmount);
        repository.save(order);
        new InvoiceGenerator().generate(order, discountAmount);
        notification.notify(order.getCustomer(), "Success");
    }

    public List<Order> getAllOrders() { return repository.findAll(); }
}