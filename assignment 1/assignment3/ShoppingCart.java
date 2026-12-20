import java.util.LinkedHashMap;
import java.util.Map;

/** Holds chosen products and quantities (Assignment 2) - remove(), clear(), getItems() added for the GUI. */
public class ShoppingCart {
    private final Map<Product, Integer> items = new LinkedHashMap<>();

    /** Rejects quantities below 1 or above the stock (including what is already in the cart). */
    public boolean add(Product p, int quantity) {
        int wanted = items.getOrDefault(p, 0) + quantity;
        if (quantity <= 0 || wanted > p.getStockQuantity()) return false;
        items.put(p, wanted);
        return true;
    }
    public void remove(Product p) { items.remove(p); }
    public void clear() { items.clear(); }
    public boolean isEmpty() { return items.isEmpty(); }

    /** Read-only copy so the GUI can list the lines without changing the cart. */
    public Map<Product, Integer> getItems() { return new LinkedHashMap<>(items); }

    /** Loop adds each line; calculatePrice is polymorphic. */
    public double getTotal() {
        double total = 0;
        for (Map.Entry<Product, Integer> e : items.entrySet())
            total += e.getKey().calculatePrice(e.getValue());
        return total;
    }

    /** Called after payment: reduce stock, then empty the cart. */
    public void checkout() {
        for (Map.Entry<Product, Integer> e : items.entrySet())
            e.getKey().setStockQuantity(e.getKey().getStockQuantity() - e.getValue());
        items.clear();
    }
}
