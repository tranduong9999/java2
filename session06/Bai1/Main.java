public class Main {
    public static void main(String[] args) {
        TicketPool roomA = new TicketPool("RoomA", 5);
        TicketPool roomB = new TicketPool("RoomB", 5);

        System.out.println("--- BẮT ĐẦU CHẠY PHÒNG CHỐNG DEADLOCK ---");
        Thread q1 = new Thread(new BookingCounter("Quầy 1", roomA, roomB, true));
        Thread q2 = new Thread(new BookingCounter("Quầy 2", roomB, roomA, true));

        q1.start();
        q2.start();
    }
}