import java.util.LinkedHashMap;
import java.util.Map;

/** Additional class 2: holds chosen products and quantities. */
public class ShoppingCart {
    private final Map<Product, Integer> items = new LinkedHashMap<>();

    /** Rejects quantities below 1 or above the stock (including what is already in the cart). */
    public boolean add(Product p, int quantity) {
        int wanted = items.getOrDefault(p, 0) + quantity;
        if (quantity <= 0 || wanted > p.getStockQuantity()) return false;
        items.put(p, wanted);
        return true;
    }
    public boolean isEmpty() { return items.isEmpty(); }

    /** Loop adds each line; calculatePrice is polymorphic. */
    public double getTotal() {
        double total = 0;
        for (Map.Entry<Product, Integer> e : items.entrySet())
            total += e.getKey().calculatePrice(e.getValue());
        return total;
    }
    public void display() {
        for (Map.Entry<Product, Integer> e : items.entrySet())
            System.out.printf("%s x%d = RM%.2f%n", e.getKey().getProductName(),
                    e.getValue(), e.getKey().calculatePrice(e.getValue()));
        System.out.printf("Subtotal: RM%.2f%n", getTotal());
    }
    /** Called after payment: reduce stock, then empty the cart. */
    public void checkout() {
        for (Map.Entry<Product, Integer> e : items.entrySet())
            e.getKey().setStockQuantity(e.getKey().getStockQuantity() - e.getValue());
        items.clear();
    }
}
