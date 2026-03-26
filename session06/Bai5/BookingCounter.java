public class BookingCounter implements Runnable {
    private final String name;
    private final TicketPool pool;
    private final boolean isVIPCustomer;

    public BookingCounter(String name, TicketPool pool, boolean isVIPCustomer) {
        this.name = name;
        this.pool = pool;
        this.isVIPCustomer = isVIPCustomer;
    }

    @Override
    public void run() {
        try {
            Ticket ticket = pool.holdTicket(isVIPCustomer);
            if (ticket != null) {
                System.out.println(name + ": Đã giữ vé " + ticket.getTicketId() + (isVIPCustomer ? " (VIP)" : "") + ". Thanh toán trong 5s.");
                
                Thread.sleep(3000); 

                if (pool.confirmPayment(ticket)) {
                    System.out.println(name + ": Thanh toán thành công vé " + ticket.getTicketId());
                } else {
                    System.out.println(name + ": Thanh toán thất bại (Hết hạn giữ chỗ).");
                }
            } else {
                System.out.println(name + ": Không tìm thấy vé phù hợp.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}