/** Customer data and wallet (Assignment 2) - topUp() and getMaskedPhone() added for the GUI. */
public class Customer {
    private final String customerName;
    private final String phone;       // private data, shown masked
    private double walletBalance;     // RM

    public Customer(String customerName, String phone, double walletBalance) {
        this.customerName = customerName;
        this.phone = phone;
        this.walletBalance = Math.max(0, walletBalance);
    }
    public String getCustomerName() { return customerName; }
    public double getWalletBalance() { return walletBalance; }

    /** Phone number is never exposed: only the last 3 digits are shown. */
    public String getMaskedPhone() {
        return "****" + phone.substring(Math.max(0, phone.length() - 3));
    }

    /** Deducts money only if the balance is enough. */
    public boolean pay(double amount) {
        if (amount <= 0 || amount > walletBalance) return false;
        walletBalance -= amount;
        return true;
    }

    /** Adds money to the wallet (GUI Top Up button). */
    public boolean topUp(double amount) {
        if (amount <= 0 || amount > 100000) return false;
        walletBalance += amount;
        return true;
    }

    public void displayCustomer() {
        System.out.printf("Customer: %s | Phone: %s | Wallet: RM%.2f%n",
                customerName, getMaskedPhone(), walletBalance);
    }
}
