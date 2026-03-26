public class OrderService {
    private final OrderRepository repository;
    private final NotificationService notification;

    public OrderService(OrderRepository repository, NotificationService notification) {
        this.repository = repository;
        this.notification = notification;
    }

    public void createOrder(String orderId, String recipient) {
        repository.save(orderId);
        notification.send("Đơn hàng " + orderId + " đã được tạo", recipient);
    }
}