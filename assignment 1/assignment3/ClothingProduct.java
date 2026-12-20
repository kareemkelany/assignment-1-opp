/** Derived class 2: adds a size and a bulk discount. */
public class ClothingProduct extends Product {
    private final String size; // S, M, L, XL

    public ClothingProduct(int id, String name, double price, int stock,
                           String brand, double rating, String size) {
        super(id, name, "Clothing", price, stock, brand, rating);
        this.size = size;
    }
    public String getSize() { return size; }

    /** 10% off when buying 3 or more. */
    @Override
    public double calculatePrice(int quantity) {
        double total = getPrice() * quantity;
        if (quantity >= 3) total *= 0.90;
        return total;
    }

    @Override
    public String getPricingRule() { return "10% discount when buying 3 or more"; }

    @Override
    public String getDetails() { return super.getDetails() + "\nSize: " + size; }
}
