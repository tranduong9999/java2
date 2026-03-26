public class MainApp {
    public static void main(String[] args) throws InterruptedException {
        TicketPool pool = new TicketPool("Phòng A", 10);

        BookingCounter q1 = new BookingCounter("Quầy 1", pool);
        BookingCounter q2 = new BookingCounter("Quầy 2", pool);
        TicketSupplier supplier = new TicketSupplier(pool, 5, 3000);

        Thread t1 = new Thread(q1);
        Thread t2 = new Thread(q2);
        Thread ts = new Thread(supplier);

        t1.start();
        t2.start();
        ts.start();

        t1.join();
        t2.join();
        ts.join();

        System.out.println("\n--- TỔNG KẾT ---");
        System.out.println("Quầy 1 bán: " + q1.getSoldCount() + " vé");
        System.out.println("Quầy 2 bán: " + q2.getSoldCount() + " vé");
        System.out.println("Vé còn dư trong kho: " + pool.getAvailableCount());
    }
}