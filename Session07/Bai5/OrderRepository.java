import java.util.List;
import java.util.ArrayList;

public interface OrderRepository {
    void save(Order order);
    List<Order> findAll();
}

class DatabaseOrderRepository implements OrderRepository {
    private List<Order> orders = new ArrayList<>();
    public void save(Order order) { orders.add(order); }
    public List<Order> findAll() { return orders; }
}