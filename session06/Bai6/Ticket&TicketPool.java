import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

class Ticket {
    String id;
    boolean sold = false;
    Ticket(String id) { this.id = id; }
}

class TicketPool {
    private final String name;
    private final List<Ticket> tickets = new ArrayList<>();
    private final AtomicInteger soldCount = new AtomicInteger(0);

    public TicketPool(String name, int count) {
        this.name = name;
        for (int i = 1; i <= count; i++) {
            tickets.add(new Ticket(name + "-" + String.format("%03d", i)));
        }
    }

    public synchronized Ticket sell() {
        for (Ticket t : tickets) {
            if (!t.sold) {
                t.sold = true;
                soldCount.incrementAndGet();
                return t;
            }
        }
        return null;
    }

    public String getName() { return name; }
    public int getSold() { return soldCount.get(); }
    public int getTotal() { return tickets.size(); }
}