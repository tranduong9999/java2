public class Main {
    public static void main(String[] args) {
        TicketPool roomA = new TicketPool("Phòng A", 5);
        TicketPool roomB = new TicketPool("Phòng B", 5);

        BookingCounter q1 = new BookingCounter("Quầy 1", roomA);
        BookingCounter q2 = new BookingCounter("Quầy 2", roomB);
        TicketSupplier supplier = new TicketSupplier(roomA, roomB, 3, 3000, 3);

        Thread t1 = new Thread(q1);
        Thread t2 = new Thread(q2);
        Thread ts = new Thread(supplier);

        t1.start();
        t2.start();
        ts.start();

        try {
            Thread.sleep(12000);
            t1.interrupt();
            t2.interrupt();
            ts.interrupt();
            
            Thread.sleep(500);
            System.out.println("\n--- KẾT QUẢ CUỐI NGÀY ---");
            System.out.println("Quầy 1 bán được: " + q1.getSoldCount() + " vé");
            System.out.println("Quầy 2 bán được: " + q2.getSoldCount() + " vé");
            System.out.println("Vé còn lại phòng A: " + roomA.getRemainingCount());
            System.out.println("Vé còn lại phòng B: " + roomB.getRemainingCount());
            
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}