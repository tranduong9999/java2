public class OrderCalculator {
    private DiscountStrategy discountStrategy;

    public void setDiscountStrategy(DiscountStrategy discountStrategy) {
        this.discountStrategy = discountStrategy;
    }

    public double calculateFinalAmount(double totalAmount) {
        if (discountStrategy == null) {
            return totalAmount;
        }
        return discountStrategy.applyDiscount(totalAmount);
    }
}