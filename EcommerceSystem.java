import java.util.*;

public class EcommerceSystem {
    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Product> products = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public EcommerceSystem() {
        users.add(new User("admin", "admin123", Role.ADMIN));

        products.add(new Product(1, "Laptop", 60000, 10));
        products.add(new Product(2, "Phone", 20000, 15));
    }

    public void start() {
        while (true) {
            System.out.println("\n1.Register\n2.Login\n3.Exit");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> register();
                case 2 -> login();
                case 3 -> System.exit(0);
            }
        }
    }

    private void register() {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();
        users.add(new User(u, p, Role.CUSTOMER));
        System.out.println("Registered Successfully.");
    }

    private void login() {
        System.out.print("Username: ");
        String u = sc.nextLine();
        System.out.print("Password: ");
        String p = sc.nextLine();

        for (User user : users) {
            if (user.getUsername().equals(u) && user.validatePassword(p)) {
                if (user.getRole() == Role.ADMIN)
                    adminMenu();
                else
                    customerMenu(user);
                return;
            }
        }
        System.out.println("Invalid login.");
    }

    private void adminMenu() {
        while (true) {
            System.out.println("\n1.View Products\n2.Add Product\n3.Update Stock\n4.Logout");
            int ch = sc.nextInt();

            if (ch == 1)
                products.forEach(Product::display);

            else if (ch == 2) {
                System.out.print("ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Price: ");
                double price = sc.nextDouble();
                System.out.print("Stock: ");
                int stock = sc.nextInt();

                products.add(new Product(id, name, price, stock));
            }
            else if (ch == 3) {
                System.out.print("Product ID: ");
                int id = sc.nextInt();
                System.out.print("New Stock: ");
                int stock = sc.nextInt();

                for (Product p : products)
                    if (p.getId() == id)
                        p.setStock(stock);
            }
            else return;
        }
    }

    private void customerMenu(User user) {
        Cart cart = new Cart();

        while (true) {
            System.out.println("\n1.View Products\n2.Add to Cart\n3.View Cart\n4.Checkout\n5.My Orders\n6.Logout");
            int ch = sc.nextInt();

            if (ch == 1)
                products.forEach(Product::display);

            else if (ch == 2) {
                System.out.print("Product ID: ");
                int id = sc.nextInt();
                System.out.print("Quantity: ");
                int qty = sc.nextInt();

                for (Product p : products)
                    if (p.getId() == id)
                        cart.add(p, qty);
            }

            else if (ch == 3)
                cart.view();

            else if (ch == 4) {
                double total = cart.getTotal();
                if (total == 0) {
                    System.out.println("Cart empty.");
                    continue;
                }

                System.out.println("1.Credit\n2.UPI\n3.COD");
                int payChoice = sc.nextInt();

                PaymentStrategy payment = switch (payChoice) {
                    case 1 -> new CreditCardPayment();
                    case 2 -> new UPIPayment();
                    default -> new CashOnDelivery();
                };

                payment.pay(total);

                Order order = new Order(cart.getItems(), total);
                user.addOrder(order);
                cart.clear();
            }

            else if (ch == 5)
                user.viewOrders();

            else return;
        }
    }
}