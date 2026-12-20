/** Derived class 3 (new in Assignment 3): adds an expiry date and a bundle price. */
public class GroceryProduct extends Product {
    private final String expiryDate; // e.g. 2027-03-01

    public GroceryProduct(int id, String name, double price, int stock,
                          String brand, double rating, String expiryDate) {
        super(id, name, "Grocery", price, stock, brand, rating);
        this.expiryDate = expiryDate;
    }
    public String getExpiryDate() { return expiryDate; }

    /** Every 5th unit is free (buy 4 get 1 free). */
    @Override
    public double calculatePrice(int quantity) {
        int payable = quantity - quantity / 5;
        return getPrice() * payable;
    }

    @Override
    public String getPricingRule() { return "Buy 4 get 1 free (every 5th unit is free)"; }

    @Override
    public String getDetails() { return super.getDetails() + "\nExpires: " + expiryDate; }
}
