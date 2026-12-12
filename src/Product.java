/**
 * Product class for the Product inventory program.
 */
public class Product {
    // 1a. Fields
    private int id;
    private String name;
    private String thumbnail;
    private double price;
    private int qty;
    private String description;

    // 1b. Constructor with default values
    public Product() {
        this.id = 0;
        this.name = "Unknown";
        this.thumbnail = "";
        this.price = 0.0;
        this.qty = 0;
        this.description = "";
    }

    // Constructor with parameters (uses setters so the same validation applies)
    public Product(int id, String name, String thumbnail, double price, int qty, String description) {
        setId(id);
        setName(name);
        setThumbnail(thumbnail);
        setPrice(price);
        setQty(qty);
        setDescription(description);
    }

    // 1c. Getters and setters (with input validation)
    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("ID cannot be negative.");
        }
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Product name cannot be empty.");
        }
        this.name = name.trim();
    }

    public String getThumbnail() {
        return thumbnail;
    }

    public void setThumbnail(String thumbnail) {
        this.thumbnail = (thumbnail == null) ? "" : thumbnail.trim();
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0 || Double.isNaN(price) || Double.isInfinite(price)) {
            throw new IllegalArgumentException("Price cannot be negative.");
        }
        this.price = price;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        if (qty < 0) {
            throw new IllegalArgumentException("Quantity cannot be negative.");
        }
        this.qty = qty;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = (description == null) ? "" : description.trim();
    }

    // 1d. Display product details
    public void displayInfo() {
        System.out.println("========== PRODUCT DETAILS ==========");
        System.out.println("ID          : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Price       : " + String.format("%,.2f", price));
        System.out.println("Quantity    : " + qty);
        System.out.println("Description : " + description);
        System.out.println("=====================================");
    }

    // 2a. Check if there is enough quantity to order
    public boolean checkAvailability(int orderQty) {
        return orderQty > 0 && orderQty <= qty;
    }

    // 2b. Place an order: reduce stock and return the total price.
    //     Returns 0 if the order cannot be placed (invalid or not enough stock).
    public double placeOrder(int orderQty) {
        if (!checkAvailability(orderQty)) {
            return 0;
        }
        qty -= orderQty;
        return orderQty * price;
    }
}
