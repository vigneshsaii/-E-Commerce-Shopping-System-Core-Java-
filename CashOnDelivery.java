public class CashOnDelivery implements PaymentStrategy {
    public void pay(double amount) {
        System.out.println("Order placed with Cash on Delivery.");
    }
}