import java.util.*;
import java.util.concurrent.*;

public class SimulationManager {
    private List<TicketPool> pools = new ArrayList<>();
    private List<BookingCounter> counters = new ArrayList<>();
    private ExecutorService executor;
    private Scanner sc = new Scanner(System.in);

    public void startMenu() {
        while (true) {
            System.out.println("\n=== HỆ THỐNG MÔ PHỎNG RẠP CHIẾU PHIM ===");
            System.out.println("1. Bắt đầu mô phỏng\n2. Tạm dừng\n3. Tiếp tục\n4. Thêm vé\n5. Thống kê\n6. Quét Deadlock\n7. Thoát");
            System.out.print("Chọn: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> startSimulation();
                case 2 -> counters.forEach(BookingCounter::pause);
                case 3 -> counters.forEach(BookingCounter::resume);
                case 5 -> showStats();
                case 6 -> DeadlockDetector.check();
                case 7 -> { stopAll(); return; }
            }
        }
    }

    private void startSimulation() {
        System.out.print("Số phòng: "); int numPools = sc.nextInt();
        System.out.print("Số vé mỗi phòng: "); int numTickets = sc.nextInt();
        System.out.print("Số quầy: "); int numCounters = sc.nextInt();

        pools.clear();
        counters.clear();
        executor = Executors.newFixedThreadPool(numCounters + 2);

        for (int i = 0; i < numPools; i++) {
            pools.add(new TicketPool("Phòng " + (char)('A' + i), numTickets));
        }

        for (int i = 0; i < numCounters; i++) {
            BookingCounter bc = new BookingCounter("Quầy " + (i + 1), pools);
            counters.add(bc);
            executor.execute(bc);
        }
        System.out.println("Đã khởi tạo hệ thống.");
    }

    private void showStats() {
        System.out.println("=== THỐNG KÊ HIỆN TẠI ===");
        long totalSold = 0;
        for (TicketPool p : pools) {
            System.out.println(p.getName() + ": Đã bán " + p.getSold() + "/" + p.getTotal());
            totalSold += p.getSold();
        }
        System.out.println("Tổng doanh thu ước tính: " + (totalSold * 50000) + " VNĐ");
    }

    private void stopAll() {
        if (executor != null) {
            counters.forEach(BookingCounter::stop);
            executor.shutdownNow();
        }
        System.out.println("Kết thúc chương trình.");
    }

    public static void main(String[] args) {
        new SimulationManager().startMenu();
    }
}