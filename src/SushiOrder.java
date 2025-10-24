public class SushiOrder {
    private final double amount;
    private PaymentStrategy paymentStrategy;

    public SushiOrder(double amount) {
        this.amount = amount;
    }

    public void setPaymentStrategy(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }

    public void processOrder() {
        if (paymentStrategy == null) {
            System.out.println("Payment method not selected!");
        } else {
            paymentStrategy.pay(amount);
        }
    }
}
