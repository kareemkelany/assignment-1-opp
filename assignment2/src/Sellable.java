/** Common interface: same signatures, different behaviour in each product type (polymorphism). */
public interface Sellable {
    double calculatePrice(int quantity);
    void displayProduct();
}
