public class BookingCounter implements Runnable {
    private final String name;
    private final TicketPool poolA;
    private final TicketPool poolB;
    private final boolean fixDeadlock;

    public BookingCounter(String name, TicketPool a, TicketPool b, boolean fixDeadlock) {
        this.name = name;
        this.poolA = a;
        this.poolB = b;
        this.fixDeadlock = fixDeadlock;
    }

    @Override
    public void run() {
        while (true) {
            sellCombo();
            try { Thread.sleep(200); } catch (InterruptedException e) { break; }
        }
    }

    public void sellCombo() {
        TicketPool firstLock, secondLock;

        if (fixDeadlock) {
            if (poolA.getRoomId().compareTo(poolB.getRoomId()) < 0) {
                firstLock = poolA; secondLock = poolB;
            } else {
                firstLock = poolB; secondLock = poolA;
            }
        } else {
            firstLock = poolA; secondLock = poolB;
        }

        synchronized (firstLock) {
            System.out.println(name + ": Đã giữ khóa " + firstLock.getRoomId());
            
            try { Thread.sleep(100); } catch (InterruptedException e) {} 

            synchronized (secondLock) {
                System.out.println(name + ": Đã giữ khóa " + secondLock.getRoomId());

                String tA = poolA.pickTicket();
                String tB = poolB.pickTicket();

                if (tA != null && tB != null) {
                    System.out.println(">>> " + name + " BÁN COMBO THÀNH CÔNG: " + tA + " & " + tB);
                } else {
                    if (tA != null) poolA.returnTicket(tA);
                    if (tB != null) poolB.returnTicket(tB);
                    System.out.println(name + ": Giao dịch thất bại - Hết vé.");
                }
            }
        }
    }
}