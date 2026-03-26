public class Main {
    public static void main(String[] args) {
        OrderRepository fileRepo = new FileOrderRepository();
        NotificationService emailSvc = new EmailService();
        OrderService service1 = new OrderService(fileRepo, emailSvc);
        
        System.out.println("--- Cấu hình File & Email ---");
        service1.createOrder("ORD001", "khachhang@gmail.com");
        
        OrderRepository dbRepo = new DatabaseOrderRepository();
        NotificationService smsSvc = new SMSNotification();
        OrderService service2 = new OrderService(dbRepo, smsSvc);
        
        System.out.println("\n--- Cấu hình Database & SMS ---");
        service2.createOrder("ORD002", "0901234567");
    }
}