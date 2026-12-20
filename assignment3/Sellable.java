/** Common interface: same signatures, different behaviour in each product type (polymorphism). */
public interface Sellable {
    double calculatePrice(int quantity); // price rule differs per product type
    String getPricingRule();             // text describing that rule (shown in the GUI)
    String getDetails();                 // text description (shown in the GUI)
    void displayProduct();               // console version (kept from Assignment 2)
}
