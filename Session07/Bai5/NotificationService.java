public interface NotificationService {
    void notify(Customer customer, String message);
}

class EmailNotification implements NotificationService {
    public void notify(Customer customer, String message) {
        System.out.println("Da gui email xac nhan");
    }
}