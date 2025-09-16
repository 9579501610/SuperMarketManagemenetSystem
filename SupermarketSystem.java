import java.util.*;

// Base class Product (Encapsulation)
class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;

    public Product(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getQuantity() { return quantity; }

    public void setQuantity(int quantity) { this.quantity = quantity; }

    @Override
    public String toString() {
        return id + " - " + name + " (₹" + price + ", Stock: " + quantity + ")";
    }
}

// Inheritance
class GroceryProduct extends Product {
    private String category;

    public GroceryProduct(int id, String name, double price, int quantity, String category) {
        super(id, name, price, quantity);
        this.category = category;
    }

    public String getCategory() { return category; }

    @Override
    public String toString() {
        return super.toString() + " [Category: " + category + "]";
    }
}


class BillItem {
    private Product product;
    private int quantity;

    public BillItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    public Product getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public double getTotal() { return product.getPrice() * quantity; }

    @Override
    public String toString() {
        return product.getName() + " x " + quantity + " = ₹" + getTotal();
    }
}

// Supermarket class (Composition)
class Supermarket {
    private Map<Integer, Product> inventory = new HashMap<>();
    private List<BillItem> cart = new ArrayList<>();
    private int productCounter = 100; 

    // Add product
    public void addProduct(Product p) {
        inventory.put(p.getId(), p);
    }

    // Show products
    public void showProducts() {
        System.out.println("---- Available Products ----");
        for (Product p : inventory.values()) {
            System.out.println(p);
        }
    }

    // Search product by name
    public void searchProduct(String name) {
        boolean found = false;
        for (Product p : inventory.values()) {
            if (p.getName().equalsIgnoreCase(name)) {
                System.out.println("Found: " + p);
                found = true;
            }
        }
        if (!found) System.out.println("No product found with name: " + name);
    }

    // Add to cart
    public void addToCart(int productId, int qty) {
        Product p = inventory.get(productId);
        if (p != null && p.getQuantity() >= qty) {
            cart.add(new BillItem(p, qty));
            p.setQuantity(p.getQuantity() - qty);
            System.out.println(qty + " x " + p.getName() + " added to cart.");
        } else {
            System.out.println("Product not available or insufficient stock.");
        }
    }

    // Remove from cart
    public void removeFromCart(int productId) {
        Iterator<BillItem> it = cart.iterator();
        while (it.hasNext()) {
            BillItem item = it.next();
            if (item.getProduct().getId() == productId) {
                item.getProduct().setQuantity(item.getProduct().getQuantity() + item.getQuantity()); // restore stock
                it.remove();
                System.out.println(item.getProduct().getName() + " removed from cart.");
                return;
            }
        }
        System.out.println("Item not found in cart.");
    }

    // Add new product dynamically (Admin feature)
    public void addNewProduct(String name, double price, int quantity, String category) {
        productCounter++;
        Product p = new GroceryProduct(productCounter, name, price, quantity, category);
        addProduct(p);
        System.out.println("New product added: " + p);
    }

    // Generate bill with discount
    public void generateBill() {
        System.out.println("\n===== Final Bill =====");
        double total = 0;
        for (BillItem item : cart) {
            System.out.println(item);
            total += item.getTotal();
        }
        System.out.println("----------------------");
        if (total > 500) {
            double discount = total * 0.10;
            total -= discount;
            System.out.println("Discount Applied: ₹" + discount);
        }
        System.out.println("Total Amount: ₹" + total);
    }
}

// Main Program
public class SupermarketSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Supermarket market = new Supermarket();

        // Preloaded products
        market.addProduct(new GroceryProduct(1, "Rice", 60, 50, "Grains"));
        market.addProduct(new GroceryProduct(2, "Milk", 30, 100, "Dairy"));
        market.addProduct(new GroceryProduct(3, "Bread", 25, 40, "Bakery"));
        market.addProduct(new GroceryProduct(4, "Apple", 120, 30, "Fruits"));

        int choice;
        do {
            System.out.println("\n==== Supermarket Menu ====");
            System.out.println("1. Show Products");
            System.out.println("2. Search Product by Name");
            System.out.println("3. Add to Cart");
            System.out.println("4. Remove from Cart");
            System.out.println("5. Add New Product (Admin)");
            System.out.println("6. Generate Bill");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    market.showProducts();
                    break;
                case 2:
                    System.out.print("Enter product name to search: ");
                    String name = sc.nextLine();
                    market.searchProduct(name);
                    break;
                case 3:
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    market.addToCart(id, qty);
                    break;
                case 4:
                    System.out.print("Enter Product ID to remove from cart: ");
                    int rid = sc.nextInt();
                    market.removeFromCart(rid);
                    break;
                case 5:
                    System.out.print("Enter new product name: ");
                    String pname = sc.nextLine();
                    System.out.print("Enter price: ");
                    double price = sc.nextDouble();
                    System.out.print("Enter quantity: ");
                    int q = sc.nextInt();
                    sc.nextLine(); // clear buffer
                    System.out.print("Enter category: ");
                    String cat = sc.nextLine();
                    market.addNewProduct(pname, price, q, cat);
                    break;
                case 6:
                    market.generateBill();
                    break;
                case 7:
                    System.out.println("Thank you for shopping!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 7);

        sc.close();
    }
}
