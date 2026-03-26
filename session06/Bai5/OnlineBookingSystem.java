import java.util.*;

public class OnlineBookingSystem {
    public static void main(String[] args) {
        TicketPool poolA = new TicketPool("A", 5);
        TicketPool poolB = new TicketPool("B", 5);
        TicketPool poolC = new TicketPool("C", 5);
        List<TicketPool> allPools = Arrays.asList(poolA, poolB, poolC);

        Thread timeoutThread = new Thread(new TimeoutManager(allPools));
        timeoutThread.setDaemon(true);
        timeoutThread.start();

        Thread q1 = new Thread(new BookingCounter("Quầy 1", poolA, true));
        Thread q2 = new Thread(new BookingCounter("Quầy 2", poolA, false));
        Thread q3 = new Thread(new BookingCounter("Quầy 3", poolA, false));
        
        q1.start();
        try { Thread.sleep(1000); } catch (InterruptedException e) {}
        q2.start();
        q3.start();
    }
}