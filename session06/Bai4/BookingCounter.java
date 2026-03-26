import java.util.Random;

public class BookingCounter implements Runnable {
    private String counterName;
    private TicketPool roomA;
    private TicketPool roomB;
    private int soldCount = 0;
    private Random random = new Random();

    public BookingCounter(String name, TicketPool a, TicketPool b) {
        this.counterName = name;
        this.roomA = a;
        this.roomB = b;
    }

    @Override
    public void run() {
        while (true) {
            if (roomA.getRemainingCount() == 0 && roomB.getRemainingCount() == 0) {
                break;
            }

            TicketPool targetPool = random.nextBoolean() ? roomA : roomB;
            Ticket ticket = targetPool.sellTicket();

            if (ticket == null) {
                targetPool = (targetPool == roomA) ? roomB : roomA;
                ticket = targetPool.sellTicket();
            }

            if (ticket != null) {
                soldCount++;
                System.out.println(counterName + " đã bán vé: " + ticket.getTicketId());
                
                try {
                    Thread.sleep(100); 
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public int getSoldCount() { return soldCount; }
}