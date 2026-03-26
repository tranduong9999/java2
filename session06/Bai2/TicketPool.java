import java.util.ArrayList;
import java.util.List;

public class TicketPool {
    private final String roomId;
    private final List<String> tickets = new ArrayList<>();
    private int ticketCount = 0;

    public TicketPool(String roomId, int initialCount) {
        this.roomId = roomId;
        addTickets(initialCount);
    }

    public String getRoomId() { return roomId; }

    public synchronized String sellTicket(String counterName) throws InterruptedException {
        while (tickets.isEmpty()) {
            System.out.println(counterName + ": Hết vé " + roomId + ", đang chờ...");
            wait();
        }
        return tickets.remove(0);
    }

    public synchronized void addTickets(int count) {
        for (int i = 0; i < count; i++) {
            ticketCount++;
            tickets.add(roomId.substring(roomId.length() - 1) + "-" + String.format("%03d", ticketCount));
        }
        System.out.println("NHÀ CUNG CẤP: Đã thêm " + count + " vé vào " + roomId);
        notifyAll();
    }
}