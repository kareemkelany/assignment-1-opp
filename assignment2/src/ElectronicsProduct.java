/** Derived class: adds a warranty and a handling fee per unit. */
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
    public void displayProduct() {
        super.displayProduct();
        System.out.println("    Warranty: " + warrantyMonths + " months");
    }
}
