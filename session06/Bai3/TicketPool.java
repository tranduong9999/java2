import java.util.LinkedList;
import java.util.Queue;

public class TicketPool {
    private String roomName;
    private Queue<Ticket> tickets = new LinkedList<>();
    private int ticketIndex = 1; 

    public TicketPool(String roomName, int initialCount) {
        this.roomName = roomName;
        addTickets(initialCount);
    }

    public synchronized void addTickets(int count) {
        for (int i = 0; i < count; i++) {
            String code = roomName.substring(0, 1).toUpperCase() + "-" + String.format("%03d", ticketIndex++);
            tickets.add(new Ticket(code));
        }
    }

    public synchronized Ticket buyTicket() {
        return tickets.poll();
    }

    public synchronized int getRemainingCount() {
        return tickets.size();
    }

    public String getRoomName() {
        return roomName;
    }
}