import java.util.HashMap;

public class Order {
    private HashMap<Product, Integer> items;
    private double total;
    private OrderStatus status;

    public Order(HashMap<Product, Integer> items, double total) {
        this.items = new HashMap<>(items);
        this.total = total;
        this.status = OrderStatus.PLACED;
    }

    public void updateStatus(OrderStatus status) {
        this.status = status;
    }

    public void display() {
        System.out.println("Order Status: " + status);
        for (Product p : items.keySet()) {
            System.out.println(p.getName() + " x " + items.get(p));
        }
        System.out.println("Total: ₹" + total);
        System.out.println("------------------");
    }
}