import java.util.HashMap;
import java.util.Map;

public class Cart {
    private HashMap<Product, Integer> items = new HashMap<>();

    public void add(Product p, int quantity) {
        if (p.getStock() < quantity) {
            System.out.println("Not enough stock.");
            return;
        }

        items.put(p, items.getOrDefault(p, 0) + quantity);
        p.reduceStock(quantity);
    }

    public double getTotal() {
        double total = 0;
        for (Map.Entry<Product, Integer> e : items.entrySet()) {
            total += e.getKey().getPrice() * e.getValue();
        }
        return total;
    }

    public HashMap<Product, Integer> getItems() {
        return items;
    }

    public void clear() {
        items.clear();
    }

    public void view() {
        for (Map.Entry<Product, Integer> e : items.entrySet()) {
            System.out.println(e.getKey().getName() + " x " + e.getValue());
        }
        System.out.println("Total: ₹" + getTotal());
    }
}