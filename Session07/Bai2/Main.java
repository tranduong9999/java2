public class Main {
    public static void main(String[] args) {
        double total = 1000000;
        OrderCalculator calculator = new OrderCalculator();

        calculator.setDiscountStrategy(new PercentageDiscount(10));
        System.out.println("Số tiền sau giảm (10%): " + String.format("%.0f", calculator.calculateFinalAmount(total)));

        calculator.setDiscountStrategy(new FixedDiscount(50000));
        System.out.println("Số tiền sau giảm (Cố định 50k): " + String.format("%.0f", calculator.calculateFinalAmount(total)));

        calculator.setDiscountStrategy(new NoDiscount());
        System.out.println("Số tiền sau giảm (Không giảm): " + String.format("%.0f", calculator.calculateFinalAmount(total)));

        calculator.setDiscountStrategy(new HolidayDiscount());
        System.out.println("Số tiền sau giảm (Holiday 15%): " + String.format("%.0f", calculator.calculateFinalAmount(total)));
    }
}