import java.util.ArrayList;

public class User {
    private String username;
    private String password;
    private Role role;
    private ArrayList<Order> orders = new ArrayList<>();

    public User(String username, String password, Role role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() { return username; }
    public Role getRole() { return role; }

    public boolean validatePassword(String input) {
        return password.equals(input);
    }

    public void addOrder(Order order) {
        orders.add(order);
    }

    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
        } else {
            for (Order order : orders)
                order.display();
        }
    }
}