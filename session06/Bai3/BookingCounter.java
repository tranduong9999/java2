public class BookingCounter implements Runnable {
    private String counterName;
    private TicketPool pool;
    private int soldCount = 0;

    public BookingCounter(String name, TicketPool pool) {
        this.counterName = name;
        this.pool = pool;
    }

    @Override
    public void run() {
        while (true) {
            Ticket t = pool.buyTicket();
            if (t != null) {
                soldCount++;
                System.out.println(counterName + " đã bán vé: " + t.getTicketCode());
                try { Thread.sleep(400); } catch (InterruptedException e) { break; }
            } else {
                try { Thread.sleep(1000); } catch (InterruptedException e) { break; }
            }
        }
    }

    public int getSoldCount() {
        return soldCount;
    }
}