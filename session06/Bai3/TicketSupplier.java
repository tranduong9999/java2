public class TicketSupplier implements Runnable {
    private TicketPool poolA;
    private TicketPool poolB;
    private int supplyCount;
    private int interval;
    private int rounds;

    public TicketSupplier(TicketPool poolA, TicketPool poolB, int supplyCount, int interval, int rounds) {
        this.poolA = poolA;
        this.poolB = poolB;
        this.supplyCount = supplyCount;
        this.interval = interval;
        this.rounds = rounds;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < rounds; i++) {
                Thread.sleep(interval); 
                
                poolA.addTickets(supplyCount);
                poolB.addTickets(supplyCount);
                
                System.out.println("\n[HỆ THỐNG] Nhà cung cấp: Đã thêm " + supplyCount + " vé vào " + poolA.getRoomName());
                System.out.println("[HỆ THỐNG] Nhà cung cấp: Đã thêm " + supplyCount + " vé vào " + poolB.getRoomName() + "\n");
            }
        } catch (InterruptedException e) {
            System.out.println("Nhà cung cấp bị ngắt quãng.");
        }
    }
}