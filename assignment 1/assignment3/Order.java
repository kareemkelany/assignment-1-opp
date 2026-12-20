/** Turns a cart into a paid order (Assignment 2) - getters added so the GUI can show a receipt. */
public class Order {
    private static final double FREE_SHIPPING_OVER = 2000; // same rule as Assignment 1
    private static final double SHIPPING_FEE = 15;
    private String orderStatus = "Pending";
    private String paymentMethod = "-";
    private double lastBill = 0;

    public String getOrderStatus() { return orderStatus; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getLastBill() { return lastBill; }

    public double calculateBill(ShoppingCart cart) {
        double total = cart.getTotal();
        return total > FREE_SHIPPING_OVER ? total : total + SHIPPING_FEE;
    }

    /** choice 1 = Wallet, 2 = Cash on delivery. */
    public boolean place(Customer customer, ShoppingCart cart, int choice) {
        if (cart.isEmpty()) return false;
        double bill = calculateBill(cart);
        switch (choice) {
            case 1:
                if (!customer.pay(bill)) return false; // not enough money
                paymentMethod = "Wallet";
                break;
            case 2:
                paymentMethod = "Cash on delivery";
                break;
            default:
                return false;
        }
        cart.checkout();
        lastBill = bill;
        orderStatus = "Confirmed";
        return true;
    }
}
