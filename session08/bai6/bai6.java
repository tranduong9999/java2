import java.util.Scanner;

interface DiscountStrategy {
    double calculateDiscount(double amount);
}

interface PaymentMethod {
    void process(double amount);
}

interface NotificationService {
    void send(String message);
}

class WebsiteDiscount implements DiscountStrategy {
    public double calculateDiscount(double amount) { return amount * 0.1; }
}

class CreditCardPayment implements PaymentMethod {
    public void process(double amount) { System.out.println("Xu ly thanh toan the tin dung: " + amount); }
}

class EmailNotification implements NotificationService {
    public void send(String message) { System.out.println("Gui email: " + message); }
}

class FirstTimeDiscount implements DiscountStrategy {
    public double calculateDiscount(double amount) { return amount * 0.15; }
}

class MomoPayment implements PaymentMethod {
    public void process(double amount) { System.out.println("Xu ly thanh toan MoMo: " + amount); }
}

class PushNotification implements NotificationService {
    public void send(String message) { System.out.println("Gui push notification: " + message); }
}

class MemberDiscount implements DiscountStrategy {
    public double calculateDiscount(double amount) { return amount * 0.05; }
}

class CODPayment implements PaymentMethod {
    public void process(double amount) { System.out.println("Xu ly thanh toan tien mat (COD): " + amount); }
}

class PrintReceipt implements NotificationService {
    public void send(String message) { System.out.println("In hoa don tai quay: " + message); }
}

interface SalesChannelFactory {
    DiscountStrategy createDiscountStrategy();
    PaymentMethod createPaymentMethod();
    NotificationService createNotificationService();
}

class WebsiteFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() { return new WebsiteDiscount(); }
    public PaymentMethod createPaymentMethod() { return new CreditCardPayment(); }
    public NotificationService createNotificationService() { return new EmailNotification(); }
}

class MobileAppFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() { return new FirstTimeDiscount(); }
    public PaymentMethod createPaymentMethod() { return new MomoPayment(); }
    public NotificationService createNotificationService() { return new PushNotification(); }
}

class POSFactory implements SalesChannelFactory {
    public DiscountStrategy createDiscountStrategy() { return new MemberDiscount(); }
    public PaymentMethod createPaymentMethod() { return new CODPayment(); }
    public NotificationService createNotificationService() { return new PrintReceipt(); }
}

class OrderService {
    private DiscountStrategy discount;
    private PaymentMethod payment;
    private NotificationService notification;

    public OrderService(SalesChannelFactory factory) {
        this.discount = factory.createDiscountStrategy();
        this.payment = factory.createPaymentMethod();
        this.notification = factory.createNotificationService();
    }

    public void checkout(String product, double price, int quantity) {
        double total = price * quantity;
        double discountAmount = discount.calculateDiscount(total);
        double finalAmount = total - discountAmount;

        System.out.println("San pham: " + product + " gia " + price + ", so luong " + quantity);
        System.out.println("Ap dung giam gia: " + discountAmount);
        payment.process(finalAmount);
        notification.send("Don hang thanh cong");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SalesChannelFactory factory = null;

        while (true) {
            System.out.println("\nChon kenh ban hang: 1. Website | 2. Mobile App | 3. POS | 4. Thoat");
            int choice = Integer.parseInt(sc.nextLine());

            if (choice == 4) break;

            factory = switch (choice) {
                case 1 -> {
                    System.out.println("Ban da chon kenh Website");
                    yield new WebsiteFactory();
                }
                case 2 -> {
                    System.out.println("Ban da chon kenh Mobile App");
                    yield new MobileAppFactory();
                }
                case 3 -> {
                    System.out.println("Ban da chon kenh POS");
                    yield new POSFactory();
                }
                default -> null;
            };

            if (factory != null) {
                OrderService service = new OrderService(factory);
                System.out.print("Nhap ten san pham: ");
                String name = sc.nextLine();
                System.out.print("Nhap gia: ");
                double price = Double.parseDouble(sc.nextLine());
                
                service.checkout(name, price, 1);
            }
        }
        sc.close();
    }
}