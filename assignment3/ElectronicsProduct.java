/** Derived class 1: adds a warranty and a handling fee per unit. */
public class ElectronicsProduct extends Product {
    private static final double HANDLING_FEE = 10; // RM per unit
    private final int warrantyMonths;              // warranty length

    public ElectronicsProduct(int id, String name, double price, int stock,
                              String brand, double rating, int warrantyMonths) {
        super(id, name, "Electronics", price, stock, brand, rating);
        this.warrantyMonths = warrantyMonths;
    }
    public int getWarrantyMonths() { return warrantyMonths; }

    @Override
    public double calculatePrice(int quantity) { return (getPrice() + HANDLING_FEE) * quantity; }

    @Override
    public String getPricingRule() { return "RM10 handling fee added to every unit"; }

    @Override
    public String getDetails() { return super.getDetails() + "\nWarranty: " + warrantyMonths + " months"; }
}
