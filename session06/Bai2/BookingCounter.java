public class BookingCounter implements Runnable {
    private final String name;
    private final TicketPool pool;

    public BookingCounter(String name, TicketPool pool) {
        this.name = name;
        this.pool = pool;
    }

    @Override
    public void run() {
        try {
            while (true) {
                String ticket = pool.sellTicket(name);
                System.out.println(name + " bán vé " + ticket);
                
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            System.out.println(name + " đã dừng hoạt động.");
        }
    }
}