import java.util.LinkedList;
import java.util.Queue;

public class TicketPool {
    private final String roomName;
    private final Queue<Ticket> tickets = new LinkedList<>();
    private int ticketIndex = 1;
    private boolean supplierActive = true; // Cờ kiểm soát để quầy dừng hẳn khi supplier nghỉ

    public TicketPool(String roomName, int initialCount) {
        this.roomName = roomName;
        addTickets(initialCount);
    }

    public synchronized Ticket sellTicket(String counterName) throws InterruptedException {
        while (tickets.isEmpty()) {
            if (!supplierActive) return null;
            System.out.println(counterName + ": Hết vé " + roomName + ", đang chờ...");
            wait(); 
        }
        return tickets.poll();
    }

    public synchronized void addTickets(int count) {
        for (int i = 0; i < count; i++) {
            tickets.add(new Ticket(roomName.charAt(roomName.length()-1) + "-" + (ticketIndex++)));
        }
        System.out.println(">>> Nhà cung cấp đã thêm " + count + " vé vào " + roomName);
        notifyAll(); 
    }

    public synchronized void stopSupplier() {
        this.supplierActive = false;
        notifyAll();
    }

    public synchronized int getAvailableCount() {
        return tickets.size();
    }

    public String getRoomName() { return roomName; }
}