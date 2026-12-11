import java.util.*;

interface CartItem {
    double getPrice();
    void display(String indent);
}

class Product implements CartItem {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public void display(String indent) {
        System.out.println(indent + "Product: " + name + ", Price: $" + price);
    }
}

class ProductBundle implements CartItem {
    private String bundleName;
    private List<CartItem> items = new ArrayList<>();

    public ProductBundle(String name) {
        this.bundleName = name;
    }

    public void addProduct(CartItem item) {
        items.add(item);
    }

    public double getPrice() {
        double total = 0;
        for (CartItem item : items) {
            total += item.getPrice();
        }
        return total;
    }

    public void display(String indent) {
        System.out.println(indent + "Product Bundle: " + bundleName);
        for (CartItem item : items) {
            item.display(indent + "  ");
        }
        System.out.println(indent + "Total Price: $" + getPrice());
    }
}

public class Main {
    public static void main(String[] args) {
        // Individual products
        CartItem laptop = new Product("Laptop", 1200);
        CartItem mouse = new Product("Mouse", 25);
        CartItem keyboard = new Product("Keyboard", 45);

        // Combo deals (bundles)
        ProductBundle officeSetup = new ProductBundle("Office Setup");
        officeSetup.addProduct(laptop);
        officeSetup.addProduct(mouse);
        officeSetup.addProduct(keyboard);

        // Back to School Kit
        ProductBundle schoolKit = new ProductBundle("Back to School Kit");
        schoolKit.addProduct(new Product("Notebook", 5));
        schoolKit.addProduct(new Product("Pen", 2));
        schoolKit.addProduct(new Product("Pencil", 1));


        // Add everything to cart
        List<CartItem> cart = new ArrayList<>();
        cart.add(officeSetup);
        cart.add(schoolKit);

        // Display cart items
        System.out.println("Shopping Cart:");
        double totalPrice = 0;
        for (CartItem item : cart) {
            item.display("  ");
            totalPrice += item.getPrice();
        }
        System.out.println("Total Price: $" + totalPrice);
    }
}