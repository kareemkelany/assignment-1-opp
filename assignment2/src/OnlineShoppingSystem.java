import java.util.Scanner;

/** Main class: creates the objects and runs the shopping menu. */
public class OnlineShoppingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product[] products = {
            new ElectronicsProduct(101, "Laptop", 3500, 20, "Dell", 4.8, 24),
            new ClothingProduct(201, "T-Shirt", 40, 50, "Uniqlo", 4.5, "M")
        };
        Customer customer = new Customer("Kareem", "0123456789", 5000);
        ShoppingCart cart = new ShoppingCart();
        customer.displayCustomer();

        int choice;
        do { // menu repeats until 0
            System.out.println("\n1) Products 2) Add to cart 3) View cart 4) Checkout 0) Exit");
            choice = readInt(sc, "Choice: ", 0, 4);
            switch (choice) {
                case 1:
                    for (Product p : products) p.displayProduct(); // polymorphism
                    break;
                case 2:
                    int id = readInt(sc, "Product ID: ", 1, 999);
                    Product found = null;
                    for (Product p : products)
                        if (p.getProductId() == id) found = p;
                    if (found == null) System.out.println("Product not found");
                    else if (cart.add(found, readInt(sc, "Quantity: ", 1, 100))) System.out.println("Added");
                    else System.out.println("Not enough stock");
                    break;
                case 3:
                    cart.display();
                    break;
                case 4:
                    if (cart.isEmpty()) System.out.println("Cart is empty");
                    else if (!new Order().place(customer, cart, readInt(sc, "1) Wallet 2) Cash: ", 1, 2)))
                        System.out.println("Payment failed: insufficient balance");
                    else customer.displayCustomer();
                    break;
                default:
                    System.out.println("Goodbye");
            }
        } while (choice != 0);
    }

    /** Repeats the prompt until a whole number in range is entered (from Assignment 1). */
    private static int readInt(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = Integer.parseInt(sc.nextLine().trim());
                if (value >= min && value <= max) return value;
            } catch (NumberFormatException e) {
                // fall through to the message below
            }
            System.out.println("Enter a number from " + min + " to " + max);
        }
    }
}
