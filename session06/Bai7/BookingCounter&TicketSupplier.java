class BookingCounter implements Runnable {
    private final String name;
    private final TicketPool pool;
    private int soldCount = 0;

    public BookingCounter(String name, TicketPool pool) {
        this.name = name;
        this.pool = pool;
    }

    @Override
    public void run() {
        try {
            while (true) {
                Ticket t = pool.sellTicket(name);
                if (t == null) break; 

                soldCount++;
                System.out.println(name + " bán vé: " + t.getCode());
                Thread.sleep(500); 
            }
        } catch (InterruptedException e) {
            System.out.println(name + " bị gián đoạn.");
        }
    }

    public int getSoldCount() { return soldCount; }
}

class TicketSupplier implements Runnable {
    private final TicketPool pool;
    private final int supplyCount;
    private final int interval;

    public TicketSupplier(TicketPool pool, int supplyCount, int interval) {
        this.pool = pool;
        this.supplyCount = supplyCount;
        this.interval = interval;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < 3; i++) {
                Thread.sleep(interval);
                pool.addTickets(supplyCount);
            }
            pool.stopSupplier();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}