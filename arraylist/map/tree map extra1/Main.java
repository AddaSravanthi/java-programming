import java.util.*;

// Product class
class Product {
    private int productId;
    private String productName;
    private double productPrice;

    // Constructor
    Product(int productId, String productName, double productPrice) {
        this.productId = productId;
        this.productName = productName;
        this.productPrice = productPrice;
    }

    // Getters
    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public double getProductPrice() { return productPrice; }

    // Display format
    public String toString() {
        return productId + " " + productName + " " + productPrice;
    }
}

// Class with display method
class CollectionFramework {
    void display(TreeMap<Product, String> map) {
        for (Map.Entry<Product, String> entry : map.entrySet()) {
            Product p = entry.getKey();
            String company = entry.getValue();

            System.out.println(
                p.getProductId() + " " +
                p.getProductName() + " " +
                p.getProductPrice() + " " +
                company
            );
        }
    }
}

// Main class
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Comparator for descending order by price
        Comparator<Product> comp = (p1, p2) ->
            Double.compare(p2.getProductPrice(), p1.getProductPrice());

        TreeMap<Product, String> map = new TreeMap<>(comp);

        // Taking 5 product inputs
        for (int i = 1; i <= 5; i++) {
            System.out.println("Enter productId, productName, productPrice, company:");
            int id = sc.nextInt();
            String name = sc.next();
            double price = sc.nextDouble();
            String company = sc.next();

            map.put(new Product(id, name, price), company);
        }

        // Display
        CollectionFramework cf = new CollectionFramework();
        System.out.println("\nProducts sorted by price (descending):");
        cf.display(map);
    }
}