public class Main {
    public static void main(String[] args) {
        SushiOrder order = new SushiOrder(4500.0);

        order.setPaymentStrategy(new CreditCardPayment("1234-5678-9012-3456"));
        order.processOrder();

        order.setPaymentStrategy(new PayPalPayment("temirlan@gmail.com"));
        order.processOrder();
    }
}
