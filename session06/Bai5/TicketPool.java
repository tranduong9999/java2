import java.util.*;

public class TicketPool {
    private final String roomName;
    private final List<Ticket> tickets = new ArrayList<>();

    public TicketPool(String roomName, int capacity) {
        this.roomName = roomName;
        for (int i = 1; i <= capacity; i++) {
            tickets.add(new Ticket(roomName + "-" + String.format("%03d", i), i <= 2));
        }
    }

    public synchronized Ticket holdTicket(boolean requestVIP) throws InterruptedException {
        while (true) {
            for (Ticket t : tickets) {
                if (t.isAvailable() && (t.isVIP() == requestVIP)) {
                    t.hold(5000);
                    return t;
                }
            }
            wait(1000);
            return null; 
        }
    }

    public synchronized boolean confirmPayment(Ticket ticket) {
        if (ticket.isHeld() && System.currentTimeMillis() <= ticket.getHoldExpiryTime()) {
            ticket.sell();
            return true;
        }
        return false;
    }

    public synchronized void releaseExpired() {
        long now = System.currentTimeMillis();
        for (Ticket t : tickets) {
            if (t.isHeld() && now > t.getHoldExpiryTime()) {
                System.out.println("TimeoutManager: Vé " + t.getTicketId() + " hết hạn, trả lại kho.");
                t.release();
                notifyAll();
            }
        }
    }

    public String getRoomName() { return roomName; }
}