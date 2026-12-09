/** Additional class 1: customer data and wallet. */
public class Customer {
    private final String customerName;
    private final String phone;     // private data, shown masked
    private double walletBalance;   // RM

    public Customer(String customerName, String phone, double walletBalance) {
        this.customerName = customerName;
        this.phone = phone;
        this.walletBalance = Math.max(0, walletBalance);
    }
    public String getCustomerName() { return customerName; }
    public double getWalletBalance() { return walletBalance; }

    /** Deducts money only if the balance is enough. */
    public boolean pay(double amount) {
        if (amount <= 0 || amount > walletBalance) return false;
        walletBalance -= amount;
        return true;
    }
    public void displayCustomer() {
        String last = phone.substring(Math.max(0, phone.length() - 3));
        System.out.printf("Customer: %s | Phone: ****%s | Wallet: RM%.2f%n",
                customerName, last, walletBalance);
    }
}
