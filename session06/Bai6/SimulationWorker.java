import java.util.*;

class BookingCounter implements Runnable {
    private final String name;
    private final List<TicketPool> pools;
    private volatile boolean running = true;
    private final Object pauseLock = new Object();
    private boolean paused = false;

    public BookingCounter(String name, List<TicketPool> pools) {
        this.name = name;
        this.pools = pools;
    }

    public void pause() { synchronized (pauseLock) { paused = true; } }
    public void resume() { synchronized (pauseLock) { paused = false; pauseLock.notifyAll(); } }
    public void stop() { running = false; resume(); }

    @Override
    public void run() {
        Random rand = new Random();
        while (running) {
            synchronized (pauseLock) {
                while (paused) {
                    try { pauseLock.wait(); } catch (InterruptedException e) { return; }
                }
            }

            TicketPool pool = pools.get(rand.nextInt(pools.size()));
            Ticket t = pool.sell();
            if (t != null) {
                System.out.println(name + " bán vé " + t.id);
            }

            try { Thread.sleep(800 + rand.nextInt(500)); } catch (InterruptedException e) { break; }
        }
    }
}