public class Ticket {
    private final String ticketId;
    private boolean isHeld = false;
    private boolean isSold = false;
    private long holdExpiryTime = 0;
    private final boolean isVIP;

    public Ticket(String ticketId, boolean isVIP) {
        this.ticketId = ticketId;
        this.isVIP = isVIP;
    }

    public String getTicketId() { return ticketId; }
    public synchronized boolean isAvailable() { return !isHeld && !isSold; }
    public synchronized boolean isHeld() { return isHeld; }
    public synchronized boolean isSold() { return isSold; }
    public synchronized boolean isVIP() { return isVIP; }
    public long getHoldExpiryTime() { return holdExpiryTime; }

    public synchronized void hold(long durationMillis) {
        this.isHeld = true;
        this.holdExpiryTime = System.currentTimeMillis() + durationMillis;
    }

    public synchronized void release() {
        this.isHeld = false;
        this.holdExpiryTime = 0;
    }

    public synchronized void sell() {
        this.isSold = true;
        this.isHeld = false;
    }
}