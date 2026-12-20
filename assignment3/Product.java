/** Base class, continued from Assignment 2. Abstract: every real product has a specific type. */
public abstract class Product implements Sellable {
    // Private attributes (encapsulation)
    private final int productId;   // unique identifier
    private String productName;    // name shown to customer
    private String category;       // product group
    private double price;          // unit price in RM
    private int stockQuantity;     // units available
    private String brand;          // manufacturer
    private double rating;         // 0 to 5

    /** Initialises all attributes; numeric setters validate their values. */
    public Product(int productId, String productName, String category,
                   double price, int stockQuantity, String brand, double rating) {
        this.productId = productId;
        setProductName(productName);
        setCategory(category);
        setPrice(price);
        setStockQuantity(stockQuantity);
        setBrand(brand);
        setRating(rating);
    }

    // Getters
    public int getProductId() { return productId; }
    public String getProductName() { return productName; }
    public String getCategory() { return category; }
    public double getPrice() { return price; }
    public int getStockQuantity() { return stockQuantity; }
    public String getBrand() { return brand; }
    public double getRating() { return rating; }

    // Setters (numeric values are validated)
    public void setProductName(String name) { this.productName = name; }
    public void setCategory(String category) { this.category = category; }
    public void setBrand(String brand) { this.brand = brand; }
    public void setPrice(double price) {
        if (price <= 0) throw new IllegalArgumentException("Price must be positive");
        this.price = price;
    }
    public void setStockQuantity(int stock) {
        if (stock < 0) throw new IllegalArgumentException("Stock cannot be negative");
        this.stockQuantity = stock;
    }
    public void setRating(double rating) {
        if (rating < 0 || rating > 5) throw new IllegalArgumentException("Rating is 0 to 5");
        this.rating = rating;
    }

    /** Base text; derived classes override it and call super.getDetails() first. */
    @Override
    public String getDetails() {
        return String.format("[%d] %s %s (%s)%nPrice: RM%.2f | Stock: %d | Rating: %.1f",
                productId, brand, productName, category, price, stockQuantity, rating);
    }

    /** Console output now simply prints the (polymorphic) details text. */
    @Override
    public void displayProduct() { System.out.println(getDetails()); }
}
