package Behavioral.Strategy;

public class ShoppingCart {
    PaymentStrategy paymentStrategy;
    public ShoppingCart(PaymentStrategy paymentStrategy) {
        this.paymentStrategy = paymentStrategy;
    }
    public void checkout() {
        paymentStrategy.pay();
        System.out.println("Payment successful");
    }
}
