import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/** Assignment 3: Swing GUI for the Online Shopping System, built on the Assignment 2 class hierarchy. */
public class ShoppingGUI extends JFrame {
    // ---------- Model: Assignment 2 classes ----------
    private final List<Product> catalogue = new ArrayList<>(); // base-class references hold derived objects
    private final List<Product> shown = new ArrayList<>();     // products currently listed in the catalogue table
    private final List<Product> cartRows = new ArrayList<>();  // products currently listed in the cart table
    private final Customer customer = new Customer("Kareem", "0123456789", 5000);
    private final ShoppingCart cart = new ShoppingCart();

    // ---------- GUI components ----------
    private final JLabel customerLabel = new JLabel();
    private final JTextField searchField = new JTextField(12);
    private final JComboBox<String> categoryBox =
            new JComboBox<>(new String[]{"All", "Electronics", "Clothing", "Grocery"});
    private final JCheckBox inStockOnly = new JCheckBox("In stock only", true);
    private final DefaultTableModel catalogueModel = model("ID", "Product", "Category", "Price (RM)", "Stock", "Rating");
    private final JTable productTable = new JTable(catalogueModel);
    private final JLabel badgeLabel = new JLabel(" ");
    private final JTextArea detailsArea = new JTextArea(6, 28);
    private final JSpinner qtySpinner = new JSpinner(new SpinnerNumberModel(1, 1, 100, 1));
    private final JButton checkPriceBtn = new JButton("Check Price");
    private final JButton addBtn = new JButton("Add to Cart");
    private final JButton demoBtn = new JButton("Polymorphism Demo");
    private final JLabel priceLabel = new JLabel(" ");
    private final DefaultTableModel cartModel = model("Product", "Qty", "Line total (RM)");
    private final JTable cartTable = new JTable(cartModel);
    private final JLabel subtotalValue = new JLabel("RM0.00", SwingConstants.RIGHT);
    private final JLabel shippingValue = new JLabel("RM0.00", SwingConstants.RIGHT);
    private final JLabel totalValue = new JLabel("RM0.00", SwingConstants.RIGHT);
    private final JRadioButton walletRadio = new JRadioButton("Wallet", true);
    private final JRadioButton codRadio = new JRadioButton("Cash on delivery");
    private final JButton removeBtn = new JButton("Remove Selected");
    private final JButton clearBtn = new JButton("Clear Cart");
    private final JButton topUpBtn = new JButton("Top Up Wallet");
    private final JButton checkoutBtn = new JButton("Checkout");
    private final JLabel statusLabel = new JLabel(" Ready. Select a product to begin.");

    public ShoppingGUI() {
        super("Online Shopping System - Assignment 3");
        loadProducts();
        setLayout(new BorderLayout(8, 8));
        setJMenuBar(buildMenu());
        add(buildHeader(), BorderLayout.NORTH);
        JPanel centre = new JPanel(new GridLayout(1, 2, 8, 0));
        centre.setBorder(new EmptyBorder(0, 8, 0, 8));
        centre.add(buildCataloguePanel());
        centre.add(buildCartPanel());
        add(centre, BorderLayout.CENTER);
        statusLabel.setBorder(new EmptyBorder(4, 8, 6, 8));
        add(statusLabel, BorderLayout.SOUTH);
        nameComponents();
        registerEvents();
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE); // closing is handled by the WindowListener
        setSize(1180, 700);
        setLocationRelativeTo(null);
        refreshCatalogue();
        refreshCart();
        refreshCustomer();
    }

    /** Polymorphism: every element is a Product reference, but the objects are three different subclasses. */
    private void loadProducts() {
        catalogue.add(new ElectronicsProduct(101, "Laptop", 3500, 20, "Dell", 4.8, 24));
        catalogue.add(new ElectronicsProduct(102, "Smartphone", 1800, 30, "Samsung", 4.6, 12));
        catalogue.add(new ClothingProduct(201, "T-Shirt", 40, 50, "Uniqlo", 4.5, "M"));
        catalogue.add(new ClothingProduct(202, "Jeans", 180, 25, "Levi's", 4.4, "L"));
        catalogue.add(new GroceryProduct(301, "Basmati Rice 5kg", 28, 100, "Royal", 4.3, "2027-08-30"));
        catalogue.add(new GroceryProduct(302, "Milk 1L", 7.5, 60, "Farm Fresh", 4.7, "2027-01-10"));
    }

    private static DefaultTableModel model(String... columns) {
        return new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
    }

    // ---------- Building the screen ----------
    private JMenuBar buildMenu() {
        JMenuBar bar = new JMenuBar();
        JMenu file = new JMenu("File");
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(e -> confirmExit());
        file.add(exit);
        JMenu help = new JMenu("Help");
        JMenuItem about = new JMenuItem("About");
        about.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Online Shopping System\nOOP Assignment 3 - Polymorphism and GUI (Swing)", "About",
                JOptionPane.INFORMATION_MESSAGE));
        help.add(about);
        bar.add(file);
        bar.add(help);
        return bar;
    }

    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0, 51, 102));
        header.setBorder(new EmptyBorder(10, 14, 10, 14));
        JLabel title = new JLabel("Online Shopping System");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        title.setForeground(Color.WHITE);
        customerLabel.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        header.add(customerLabel, BorderLayout.EAST);
        return header;
    }

    private JPanel buildCataloguePanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(new TitledBorder("Product Catalogue"));
        JPanel filters = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        filters.add(new JLabel("Search:"));
        filters.add(searchField);
        filters.add(new JLabel("Category:"));
        filters.add(categoryBox);
        filters.add(inStockOnly);
        productTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        productTable.setRowHeight(24);
        int[] colWidths = {45, 210, 90, 85, 55, 55};   // wide enough for brand + product name
        for (int i = 0; i < colWidths.length; i++)
            productTable.getColumnModel().getColumn(i).setPreferredWidth(colWidths[i]);

        detailsArea.setEditable(false);
        detailsArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
        badgeLabel.setFont(badgeLabel.getFont().deriveFont(Font.BOLD));
        JPanel buyRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        buyRow.add(new JLabel("Quantity:"));
        buyRow.add(qtySpinner);
        buyRow.add(checkPriceBtn);
        buyRow.add(addBtn);
        buyRow.add(demoBtn);
        priceLabel.setFont(priceLabel.getFont().deriveFont(Font.BOLD, 14f));
        priceLabel.setBorder(new EmptyBorder(2, 8, 4, 8));
        JPanel south = new JPanel(new BorderLayout());
        south.add(buyRow, BorderLayout.NORTH);
        south.add(priceLabel, BorderLayout.SOUTH);
        JPanel details = new JPanel(new BorderLayout(4, 4));
        details.setBorder(new TitledBorder("Selected product (details come from the object's own class)"));
        details.add(badgeLabel, BorderLayout.NORTH);
        details.add(new JScrollPane(detailsArea), BorderLayout.CENTER);
        details.add(south, BorderLayout.SOUTH);

        panel.add(filters, BorderLayout.NORTH);
        panel.add(new JScrollPane(productTable), BorderLayout.CENTER);
        panel.add(details, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel buildCartPanel() {
        JPanel panel = new JPanel(new BorderLayout(5, 5));
        panel.setBorder(new TitledBorder("Shopping Cart"));
        cartTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        cartTable.setRowHeight(24);

        JPanel totals = new JPanel(new GridLayout(3, 2, 4, 4));
        totals.setBorder(new EmptyBorder(4, 8, 4, 8));
        totals.add(new JLabel("Subtotal:"));
        totals.add(subtotalValue);
        totals.add(new JLabel("Shipping (free over RM2000):"));
        totals.add(shippingValue);
        JLabel totalText = new JLabel("TOTAL:");
        totalText.setFont(totalText.getFont().deriveFont(Font.BOLD, 15f));
        totalValue.setFont(totalValue.getFont().deriveFont(Font.BOLD, 15f));
        totals.add(totalText);
        totals.add(totalValue);

        ButtonGroup payGroup = new ButtonGroup(); // only one payment method at a time
        payGroup.add(walletRadio);
        payGroup.add(codRadio);
        JPanel payRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        payRow.add(new JLabel("Payment:"));
        payRow.add(walletRadio);
        payRow.add(codRadio);
        JPanel buttonRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 2));
        buttonRow.add(removeBtn);
        buttonRow.add(clearBtn);
        buttonRow.add(topUpBtn);
        buttonRow.add(checkoutBtn);

        JPanel south = new JPanel();
        south.setLayout(new BoxLayout(south, BoxLayout.Y_AXIS));
        south.add(totals);
        south.add(payRow);
        south.add(buttonRow);
        panel.add(new JScrollPane(cartTable), BorderLayout.CENTER);
        panel.add(south, BorderLayout.SOUTH);
        return panel;
    }

    /** Names are used by the screenshot/test tool and help when debugging the component tree. */
    private void nameComponents() {
        productTable.setName("productTable");
        cartTable.setName("cartTable");
        checkPriceBtn.setName("checkPriceBtn");
        addBtn.setName("addBtn");
        demoBtn.setName("demoBtn");
        removeBtn.setName("removeBtn");
        clearBtn.setName("clearBtn");
        topUpBtn.setName("topUpBtn");
        checkoutBtn.setName("checkoutBtn");
        qtySpinner.setName("qtySpinner");
        codRadio.setName("codRadio");
        walletRadio.setName("walletRadio");
        searchField.setName("searchField");
        categoryBox.setName("categoryBox");
        inStockOnly.setName("inStockOnly");
    }

    // ---------- Event handling ----------
    private void registerEvents() {
        // ActionListener: anonymous inner class (the long form)
        checkPriceBtn.addActionListener(new ActionListener() {
            @Override public void actionPerformed(ActionEvent e) { checkPrice(); }
        });
        // ActionListener: lambda expressions (the short form)
        addBtn.addActionListener(e -> addToCart());
        demoBtn.addActionListener(e -> showPolymorphismDemo());
        removeBtn.addActionListener(e -> removeFromCart());
        clearBtn.addActionListener(e -> { cart.clear(); refreshCart(); status("Cart cleared."); });
        topUpBtn.addActionListener(e -> topUp());
        checkoutBtn.addActionListener(e -> checkout());
        categoryBox.addActionListener(e -> refreshCatalogue());
        // ItemListener: fires when the check box is ticked / unticked
        inStockOnly.addItemListener(e -> refreshCatalogue());
        // KeyListener: filter the table while the user types
        searchField.addKeyListener(new KeyAdapter() {
            @Override public void keyReleased(KeyEvent e) { refreshCatalogue(); }
        });
        // ListSelectionListener: show details when a table row is selected
        productTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) showSelected();
        });
        // MouseListener: double-click a row to add one unit to the cart
        productTable.addMouseListener(new MouseAdapter() {
            @Override public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) addToCart();
            }
        });
        // WindowListener: ask before closing
        addWindowListener(new WindowAdapter() {
            @Override public void windowClosing(WindowEvent e) { confirmExit(); }
        });
    }

    /** Polymorphic call from a button click: the same line runs a different calculatePrice() per object. */
    private void checkPrice() {
        Product p = selectedProduct();                 // base-class reference
        if (p == null) { warn("Please select a product first."); return; }
        int qty = (Integer) qtySpinner.getValue();
        double total = p.calculatePrice(qty);          // dynamic method dispatch happens here
        priceLabel.setText(String.format("%d x %s = RM%.2f", qty, p.getProductName(), total));
        System.out.printf("calculatePrice(%d) on %s -> RM%.2f%n", qty, p.getClass().getSimpleName(), total);
        status("Price calculated using the " + p.getClass().getSimpleName() + " rule: " + p.getPricingRule());
    }

    /** Evidence of polymorphism: one loop, one method call, different behaviour for each object. */
    private void showPolymorphismDemo() {
        int qty = (Integer) qtySpinner.getValue();
        DefaultTableModel m = model("Product", "Actual object type", "Pricing rule", "Price for qty " + qty);
        System.out.println("--- Polymorphism demo, quantity = " + qty + " ---");
        for (Product p : catalogue) {
            double price = p.calculatePrice(qty);      // same call for every element
            m.addRow(new Object[]{p.getProductName(), p.getClass().getSimpleName(),
                    p.getPricingRule(), String.format("RM%.2f", price)});
            System.out.printf("%-18s %-20s RM%.2f%n", p.getProductName(), p.getClass().getSimpleName(), price);
        }
        JTable table = new JTable(m);
        table.setRowHeight(24);
        int[] widths = {130, 150, 290, 130};
        for (int i = 0; i < widths.length; i++) table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setPreferredSize(new Dimension(720, 175));
        JPanel content = new JPanel(new BorderLayout(0, 6));
        JLabel heading = new JLabel("Same call p.calculatePrice(" + qty + "), different results (polymorphism)");
        heading.setFont(heading.getFont().deriveFont(Font.BOLD, 14f));
        content.add(heading, BorderLayout.NORTH);
        content.add(scroll, BorderLayout.CENTER);
        JOptionPane.showMessageDialog(this, content, "Polymorphism demo", JOptionPane.INFORMATION_MESSAGE);
    }

    private void addToCart() {
        Product p = selectedProduct();
        if (p == null) { warn("Please select a product first."); return; }
        int qty = (Integer) qtySpinner.getValue();
        if (cart.add(p, qty)) {
            refreshCart();
            status("Added " + qty + " x " + p.getProductName() + " to the cart.");
        } else {
            JOptionPane.showMessageDialog(this, "Not enough stock for " + p.getProductName() + ".",
                    "Stock limit", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removeFromCart() {
        int row = cartTable.getSelectedRow();
        if (row < 0) { warn("Select a cart line to remove."); return; }
        cart.remove(cartRows.get(row));
        refreshCart();
        status("Item removed from the cart.");
    }

    private void topUp() {
        String text = JOptionPane.showInputDialog(this, "Top-up amount (RM):", "Top Up Wallet",
                JOptionPane.PLAIN_MESSAGE);
        if (text == null) return;                      // user pressed Cancel
        try {
            if (customer.topUp(Double.parseDouble(text.trim()))) {
                refreshCustomer();
                status("Wallet topped up.");
            } else {
                warn("Enter an amount between RM0.01 and RM100000.");
            }
        } catch (NumberFormatException ex) {
            warn("Please enter a valid number.");
        }
    }

    private void checkout() {
        if (cart.isEmpty()) { warn("Your cart is empty."); return; }
        Order order = new Order();
        int choice = walletRadio.isSelected() ? 1 : 2; // 1 = Wallet, 2 = Cash on delivery
        if (order.place(customer, cart, choice)) {
            JOptionPane.showMessageDialog(this, String.format("Order %s%nPayment: %s%nTotal: RM%.2f",
                    order.getOrderStatus(), order.getPaymentMethod(), order.getLastBill()),
                    "Receipt", JOptionPane.INFORMATION_MESSAGE);
            refreshCart();
            refreshCatalogue();                        // stock has changed
            refreshCustomer();
            status("Order confirmed. Thank you for shopping!");
        } else {
            JOptionPane.showMessageDialog(this, "Payment failed: insufficient wallet balance.\n"
                    + "Top up your wallet or choose Cash on delivery.", "Payment failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void confirmExit() {
        int answer = JOptionPane.showConfirmDialog(this, "Exit the shopping system?", "Confirm exit",
                JOptionPane.YES_NO_OPTION);
        if (answer == JOptionPane.YES_OPTION) System.exit(0);
    }

    // ---------- Refreshing the screen from the model ----------
    private Product selectedProduct() {
        int row = productTable.getSelectedRow();
        return row < 0 ? null : shown.get(row);
    }

    private void showSelected() {
        Product p = selectedProduct();
        if (p == null) {
            detailsArea.setText("Select a product from the table.");
            badgeLabel.setText(" ");
            priceLabel.setText(" ");
            return;
        }
        detailsArea.setText(p.getDetails() + "\nPricing rule: " + p.getPricingRule()); // polymorphic calls
        // Downcasting: subclass-only getters are not visible through a Product reference
        String extra = "";
        if (p instanceof ElectronicsProduct) extra = "Warranty " + ((ElectronicsProduct) p).getWarrantyMonths() + " months";
        else if (p instanceof ClothingProduct) extra = "Size " + ((ClothingProduct) p).getSize();
        else if (p instanceof GroceryProduct) extra = "Expires " + ((GroceryProduct) p).getExpiryDate();
        badgeLabel.setText("Object type: " + p.getClass().getSimpleName() + "   |   " + extra);
        priceLabel.setText(" ");
    }

    private void refreshCatalogue() {
        Product previous = selectedProduct();
        String query = searchField.getText().trim().toLowerCase();
        String category = (String) categoryBox.getSelectedItem();
        shown.clear();
        catalogueModel.setRowCount(0);
        for (Product p : catalogue) {
            boolean textOk = query.isEmpty() || p.getProductName().toLowerCase().contains(query)
                    || p.getBrand().toLowerCase().contains(query);
            boolean categoryOk = "All".equals(category) || p.getCategory().equals(category);
            boolean stockOk = !inStockOnly.isSelected() || p.getStockQuantity() > 0;
            if (textOk && categoryOk && stockOk) {
                shown.add(p);
                catalogueModel.addRow(new Object[]{p.getProductId(), p.getBrand() + " " + p.getProductName(),
                        p.getCategory(), String.format("%.2f", p.getPrice()), p.getStockQuantity(), p.getRating()});
            }
        }
        int again = shown.indexOf(previous);           // keep the same product selected if it is still listed
        if (again >= 0) productTable.setRowSelectionInterval(again, again);
        else showSelected();
    }

    private void refreshCart() {
        cartModel.setRowCount(0);
        cartRows.clear();
        for (Map.Entry<Product, Integer> e : cart.getItems().entrySet()) {
            Product p = e.getKey();
            cartRows.add(p);
            cartModel.addRow(new Object[]{p.getBrand() + " " + p.getProductName(), e.getValue(),
                    String.format("%.2f", p.calculatePrice(e.getValue()))}); // polymorphic price per line
        }
        double subtotal = cart.getTotal();
        double bill = cart.isEmpty() ? 0 : new Order().calculateBill(cart);
        subtotalValue.setText(String.format("RM%.2f", subtotal));
        shippingValue.setText(cart.isEmpty() ? "RM0.00" : bill == subtotal ? "FREE" : String.format("RM%.2f", bill - subtotal));
        totalValue.setText(String.format("RM%.2f", bill));
    }

    private void refreshCustomer() {
        customerLabel.setText(String.format("Customer: %s  |  Phone: %s  |  Wallet: RM%.2f",
                customer.getCustomerName(), customer.getMaskedPhone(), customer.getWalletBalance()));
    }

    private void status(String message) { statusLabel.setText(" " + message); }

    private void warn(String message) {
        JOptionPane.showMessageDialog(this, message, "Notice", JOptionPane.WARNING_MESSAGE);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { // Swing components must be created on the Event Dispatch Thread
            try { UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel"); }
            catch (Exception ignored) { /* fall back to the default look and feel */ }
            new ShoppingGUI().setVisible(true);
        });
    }
}
