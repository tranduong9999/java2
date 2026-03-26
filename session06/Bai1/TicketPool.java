import java.util.ArrayList;
import java.util.List;

public class TicketPool {
    private final String roomId;
    private final List<String> tickets = new ArrayList<>();

    public TicketPool(String roomId, int count) {
        this.roomId = roomId;
        for (int i = 1; i <= count; i++) {
            tickets.add(roomId + "-" + String.format("%03d", i));
        }
    }

    public String getRoomId() { return roomId; }

    public synchronized String pickTicket() {
        if (!tickets.isEmpty()) {
            return tickets.remove(0);
        }
        return null;
    }
    
    public synchronized void returnTicket(String ticket) {
        if (ticket != null) {
            tickets.add(0, ticket);
        }
    }
}