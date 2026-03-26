public interface DiscountStrategy {
    String getName();
    double applyDiscount(double amount);
}

class PercentageDiscount implements DiscountStrategy {
    private double rate;
    public PercentageDiscount(double rate) { this.rate = rate; }
    public String getName() { return (rate * 100) + "%"; }
    public double applyDiscount(double amount) { return amount * rate; }
}