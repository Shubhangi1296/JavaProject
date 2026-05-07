import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

class Fruit {
    int id;
    String name;
    double price;
    int quantity;

    Fruit(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }
}

public class FruitShopManagement extends JFrame {

    // Login Components
    JTextField usernameField;
    JPasswordField passwordField;

    // Main Components
    JTable table;
    DefaultTableModel model;

    JTable cartTable;
    DefaultTableModel cartModel;

    JTextField idField, nameField, priceField, quantityField, purchaseQtyField;
    JTextArea receiptArea;

    ArrayList<Fruit> fruits = new ArrayList<>();

    public FruitShopManagement() {

        // Default Fruits
        fruits.add(new Fruit(1, "Apple", 120, 50));
        fruits.add(new Fruit(2, "Banana", 40, 100));
        fruits.add(new Fruit(3, "Orange", 80, 70));
        fruits.add(new Fruit(4, "Mango", 150, 30));

        showLoginPage();
    }

    // ================= LOGIN PAGE =================
    void showLoginPage() {

        setTitle("Fruit Shop Login");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(230, 240, 255));

        JLabel title = new JLabel("Fruit Shop Management");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(70, 30, 300, 30);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(50, 90, 100, 25);

        usernameField = new JTextField();
        usernameField.setBounds(150, 90, 150, 25);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 130, 100, 25);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 130, 150, 25);

        JButton loginBtn = new JButton("Login");
        loginBtn.setBounds(140, 190, 100, 35);
        loginBtn.setBackground(new Color(0, 123, 255));
        loginBtn.setForeground(Color.WHITE);

        loginBtn.addActionListener(e -> login());

        panel.add(title);
        panel.add(userLabel);
        panel.add(usernameField);
        panel.add(passLabel);
        panel.add(passwordField);
        panel.add(loginBtn);

        add(panel);
        setVisible(true);
    }

    // ================= LOGIN FUNCTION =================
    void login() {
        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword()).trim();

        if (username.equals("admin") && password.equals("1234")) {

            getContentPane().removeAll();
            repaint();

            showMainUI();

        } else {
            JOptionPane.showMessageDialog(this,
                    "Invalid Username or Password!\nUse: admin / 1234");
        }
    }

    // ================= MAIN UI =================
    void showMainUI() {

        setTitle("Fruit Shop Management System");
        setSize(900, 600);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(235, 245, 255));

        // ===== TOP TITLE =====
        JLabel heading = new JLabel("Fruit Shop Management System",
                JLabel.CENTER);

        heading.setFont(new Font("Arial", Font.BOLD, 28));
        heading.setOpaque(true);
        heading.setBackground(new Color(0, 123, 255));
        heading.setForeground(Color.WHITE);
        heading.setPreferredSize(new Dimension(100, 60));

        mainPanel.add(heading, BorderLayout.NORTH);

        // ===== CENTER PANEL =====
        String[] columns = {"ID", "Name", "Price", "Quantity"};

        model = new DefaultTableModel(columns, 0);

        table = new JTable(model);
        table.setRowHeight(26);
        table.setSelectionBackground(new Color(180, 220, 255));
        table.setSelectionForeground(Color.BLACK);
        table.getTableHeader().setBackground(new Color(0, 82, 155));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 14));

        refreshTable();

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(0, 82, 155), 2), "Available Fruits"));

        receiptArea = new JTextArea();
        receiptArea.setEditable(false);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        receiptArea.setBackground(new Color(235, 245, 255));
        receiptArea.setLineWrap(false);
        receiptArea.setWrapStyleWord(false);
        receiptArea.setText("Purchase receipt will appear here after checkout.\n\nSelect a fruit, enter quantity, and click Add to Cart and Checkout.");

        JScrollPane receiptScroll = new JScrollPane(receiptArea);
        receiptScroll.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(0, 123, 255), 2), "Purchase Bill"));
        receiptScroll.setPreferredSize(new Dimension(0, 220));

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(235, 245, 255));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(receiptScroll, BorderLayout.SOUTH);

        // ===== FORM PANEL =====
        JPanel formPanel = new JPanel();
        formPanel.setLayout(new GridLayout(12, 2, 10, 10));
        formPanel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(0, 82, 155), 2), "Manage Fruits"));

        idField = new JTextField();
        nameField = new JTextField();
        priceField = new JTextField();
        quantityField = new JTextField();
        purchaseQtyField = new JTextField();

        formPanel.add(new JLabel("Fruit ID"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Fruit Name"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Price"));
        formPanel.add(priceField);

        formPanel.add(new JLabel("Quantity"));
        formPanel.add(quantityField);

        JButton addBtn = new JButton("Add Fruit");
        addBtn.setBackground(new Color(0, 123, 255));
        addBtn.setForeground(Color.WHITE);
        addBtn.setFont(new Font("Arial", Font.BOLD, 12));

        formPanel.add(addBtn);
        formPanel.add(new JLabel(""));

        formPanel.add(new JLabel("Purchase Quantity"));
        formPanel.add(purchaseQtyField);

        JButton addToCartBtn = new JButton("Add to Cart");
        addToCartBtn.setBackground(new Color(0, 123, 255));
        addToCartBtn.setForeground(Color.WHITE);
        addToCartBtn.setFont(new Font("Arial", Font.BOLD, 12));

        JButton checkoutBtn = new JButton("Checkout");
        checkoutBtn.setBackground(new Color(0, 150, 136));
        checkoutBtn.setForeground(Color.WHITE);
        checkoutBtn.setFont(new Font("Arial", Font.BOLD, 12));

        formPanel.add(addToCartBtn);
        formPanel.add(checkoutBtn);

        addBtn.addActionListener(e -> addFruit());
        addToCartBtn.addActionListener(e -> addToCart());
        checkoutBtn.addActionListener(e -> checkoutCart());

        String[] cartColumns = {"ID", "Name", "Unit Price", "Quantity", "Total"};
        cartModel = new DefaultTableModel(cartColumns, 0);
        cartTable = new JTable(cartModel);
        cartTable.setRowHeight(24);
        cartTable.setSelectionBackground(new Color(180, 220, 255));
        cartTable.setSelectionForeground(Color.BLACK);
        cartTable.getTableHeader().setBackground(new Color(0, 82, 155));
        cartTable.getTableHeader().setForeground(Color.WHITE);
        cartTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));

        JScrollPane cartScrollPane = new JScrollPane(cartTable);
        cartScrollPane.setBorder(BorderFactory.createTitledBorder(BorderFactory.createLineBorder(new Color(0, 123, 255), 2), "Purchase Cart"));
        cartScrollPane.setPreferredSize(new Dimension(0, 220));

        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));
        rightPanel.setBackground(new Color(235, 245, 255));
        rightPanel.add(formPanel, BorderLayout.NORTH);
        rightPanel.add(cartScrollPane, BorderLayout.CENTER);

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, centerPanel, rightPanel);
        splitPane.setResizeWeight(0.70);
        splitPane.setDividerSize(6);
        splitPane.setBorder(null);

        mainPanel.add(splitPane, BorderLayout.CENTER);

        add(mainPanel);
        revalidate();
    }

    // ================= ADD FRUIT =================
    void addFruit() {

        try {

            int id = Integer.parseInt(idField.getText());
            String name = nameField.getText();
            double price = Double.parseDouble(priceField.getText());
            int quantity = Integer.parseInt(quantityField.getText());

            fruits.add(new Fruit(id, name, price, quantity));

            refreshTable();

            JOptionPane.showMessageDialog(this,
                    "Fruit Added Successfully!");

            clearFields();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Please Enter Valid Data!");

        }
    }

    // ================= PURCHASE FRUIT =================
    void purchaseFruit() {

        try {

            int selectedRow = table.getSelectedRow();

            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this,
                        "Please Select a Fruit!");
                return;
            }

            int qty = Integer.parseInt(purchaseQtyField.getText());

            Fruit fruit = fruits.get(selectedRow);

            if (qty <= fruit.quantity && qty > 0) {

                fruit.quantity -= qty;
                double total = qty * fruit.price;

                refreshTable();

                String bill = "------ Fruit Shop Receipt ------\n"
                        + "Fruit: " + fruit.name + "\n"
                        + "ID: " + fruit.id + "\n"
                        + "Unit Price: ₹" + String.format("%.2f", fruit.price) + "\n"
                        + "Quantity: " + qty + "\n"
                        + "--------------------------------\n"
                        + "Total Amount: ₹" + String.format("%.2f", total) + "\n"
                        + "Remaining Stock: " + fruit.quantity + "\n"
                        + "Thank you for shopping with us!";

                receiptArea.setText(bill);

                JOptionPane.showMessageDialog(this,
                        "Purchase Successful!\nTotal Bill: ₹" + String.format("%.2f", total));

            } else if (qty <= 0) {

                JOptionPane.showMessageDialog(this,
                        "Enter a positive quantity!");

            } else {

                JOptionPane.showMessageDialog(this,
                        "Insufficient Stock!");

            }

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Enter Valid Quantity!");

        }
    }

    int findCartRow(int fruitId) {
        for (int i = 0; i < cartModel.getRowCount(); i++) {
            int id = Integer.parseInt(cartModel.getValueAt(i, 0).toString());
            if (id == fruitId) {
                return i;
            }
        }
        return -1;
    }

    void addToCart() {
        try {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this,
                        "Please select a fruit to add to cart!");
                return;
            }

            int qty = Integer.parseInt(purchaseQtyField.getText().trim());
            if (qty <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Enter a positive quantity!");
                return;
            }

            Fruit fruit = fruits.get(selectedRow);
            int existingQty = 0;
            int cartRow = findCartRow(fruit.id);
            if (cartRow >= 0) {
                existingQty = Integer.parseInt(cartModel.getValueAt(cartRow, 3).toString());
            }

            if (qty + existingQty > fruit.quantity) {
                JOptionPane.showMessageDialog(this,
                        "Not enough stock available for this fruit!\nAvailable: " + fruit.quantity);
                return;
            }

            int newQty = existingQty + qty;
            double itemTotal = newQty * fruit.price;
            if (cartRow >= 0) {
                cartModel.setValueAt(newQty, cartRow, 3);
                cartModel.setValueAt(String.format("%.2f", itemTotal), cartRow, 4);
            } else {
                cartModel.addRow(new Object[]{
                        fruit.id,
                        fruit.name,
                        String.format("%.2f", fruit.price),
                        newQty,
                        String.format("%.2f", itemTotal)
                });
            }

            receiptArea.setText("Added to cart: " + qty + " x " + fruit.name + "\n\nClick Checkout to complete the purchase.");
            purchaseQtyField.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Enter a valid purchase quantity!");
        }
    }

    void checkoutCart() {
        if (cartModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Cart is empty. Add items before checkout.");
            return;
        }

        double grandTotal = 0;
        StringBuilder bill = new StringBuilder();
        bill.append("====== Fruit Shop Receipt ======\n");
        bill.append(String.format("%-18s %-5s %-10s %-10s\n", "Item", "Qty", "Price", "Total"));
        bill.append("------------------------------------------------\n");

        for (int i = 0; i < cartModel.getRowCount(); i++) {
            int fruitId = Integer.parseInt(cartModel.getValueAt(i, 0).toString());
            String fruitName = cartModel.getValueAt(i, 1).toString();
            double unitPrice = Double.parseDouble(cartModel.getValueAt(i, 2).toString());
            int qty = Integer.parseInt(cartModel.getValueAt(i, 3).toString());
            double itemTotal = Double.parseDouble(cartModel.getValueAt(i, 4).toString());

            Fruit fruit = null;
            for (Fruit f : fruits) {
                if (f.id == fruitId) {
                    fruit = f;
                    break;
                }
            }
            if (fruit == null) {
                continue;
            }

            if (qty > fruit.quantity) {
                JOptionPane.showMessageDialog(this,
                        "Insufficient stock for " + fruitName + ". Please update cart.");
                return;
            }

            fruit.quantity -= qty;
            grandTotal += itemTotal;
            bill.append(String.format("%-18s %-5d ₹%-9.2f ₹%-9.2f\n", fruitName, qty, unitPrice, itemTotal));
        }

        bill.append("------------------------------------------------\n");
        bill.append(String.format("%-18s %-5s %-10s ₹%-9.2f\n", "", "", "Grand Total:", grandTotal));
        bill.append("------------------------------------------------\n");
        bill.append("Thank you for shopping with us!\n");
        bill.append("Visit again!");

        receiptArea.setText(bill.toString());

        cartModel.setRowCount(0);
        refreshTable();

        JOptionPane.showMessageDialog(this,
                "Checkout complete!\nGrand Total: ₹" + String.format("%.2f", grandTotal));
    }

    // ================= REFRESH TABLE =================
    void refreshTable() {

        model.setRowCount(0);

        for (Fruit f : fruits) {

            model.addRow(new Object[]{
                    f.id,
                    f.name,
                    f.price,
                    f.quantity
            });
        }
    }

    // ================= CLEAR FIELDS =================
    void clearFields() {

        idField.setText("");
        nameField.setText("");
        priceField.setText("");
        quantityField.setText("");
        purchaseQtyField.setText("");
    }

    // ================= MAIN METHOD =================
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new FruitShopManagement());
    }
}