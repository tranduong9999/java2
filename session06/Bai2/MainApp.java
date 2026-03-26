public class MainApp {
    public static void main(String[] args) throws InterruptedException {
        TicketPool roomA = new TicketPool("Phòng A", 2);

        Thread q1 = new Thread(new BookingCounter("Quầy 1", roomA));
        Thread q2 = new Thread(new BookingCounter("Quầy 2", roomA));

        q1.start();
        q2.start();

        Thread.sleep(2000);

        System.out.println("--- Hệ thống đang tạm dừng do hết vé ---");
        Thread.sleep(2000);

        roomA.addTickets(3);
    }
}