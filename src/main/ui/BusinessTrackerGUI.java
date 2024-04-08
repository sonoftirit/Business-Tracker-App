package ui;

import model.Financials;
import model.Inventory;
import model.Product;
import model.Sale;
import persistence.JsonReader;
import persistence.JsonWriter;
import model.Event;
import model.EventLog;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;


import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.FileNotFoundException;
import java.io.IOException;

public class BusinessTrackerGUI extends JFrame {
    private static final String JSON_STORE = "./data/businessTrackerApp.json";
    private Inventory inventory;
    private Financials financials;
    private JList<Product> productList;
    private DefaultListModel<Product> productListModel;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    public BusinessTrackerGUI() {
        super("Business Tracker App");
        inventory = new Inventory();
        financials = new Financials();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        initializeComponents();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                EventLog eventLog = EventLog.getInstance();
                for (Event event : eventLog) {
                    System.out.println(event);
                }
            }
        });

    }


    @SuppressWarnings("methodlength")
    private void initializeComponents() {
        productListModel = new DefaultListModel<>();
        productList = new JList<>(productListModel);
        productList.setBackground(Color.CYAN);
        JScrollPane scrollPane = new JScrollPane(productList);
        scrollPane.setPreferredSize(new Dimension(200, 150));
        scrollPane.getViewport().setBackground(Color.CYAN);

        JButton addButton = createButton("Add Product");
        JButton recordSaleButton = createButton("Record Sale");
        JButton viewInventoryButton = createButton("View Inventory");
        JButton viewFinancialSummaryButton = createButton("View Financial Summary");
        JButton saveButton = createButton("Save Data");
        JButton loadButton = createButton("Load Data");

        addButton.setActionCommand("Add Product");
        recordSaleButton.setActionCommand("Record Sale");
        viewInventoryButton.setActionCommand("View Inventory");
        viewFinancialSummaryButton.setActionCommand("View Financial Summary");
        saveButton.setActionCommand("Save Data");
        loadButton.setActionCommand("Load Data");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        buttonPanel.add(addButton);
        buttonPanel.add(recordSaleButton);
        buttonPanel.add(viewInventoryButton);
        buttonPanel.add(viewFinancialSummaryButton);
        buttonPanel.add(saveButton);
        buttonPanel.add(loadButton);
        buttonPanel.setBackground(Color.CYAN);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.add(scrollPane);
        mainPanel.add(buttonPanel);
        mainPanel.setBackground(Color.CYAN);

        setContentPane(mainPanel);
        pack();
    }

    private JButton createButton(String text) {
        JButton button = new JButton(text);
        button.setPreferredSize(new Dimension(200, 40));
        button.setBackground(new Color(255, 255, 224));
        button.addActionListener(this::handleButtonAction);
        return button;
    }

    private void handleButtonAction(ActionEvent e) {
        switch (e.getActionCommand()) {
            case "Add Product":
                addProduct();
                break;
            case "Record Sale":
                recordSale();
                break;
            case "View Inventory":
                viewInventory();
                break;
            case "View Financial Summary":
                viewFinancialSummary();
                break;
            case "Save Data":
                saveInventory();
                break;
            case "Load Data":
                loadInventory();
                break;
            default:
                break;
        }
    }


    // MODIFIES: this, inventory, financials, productListModel
    // EFFECTS: Creates a new product with the specified details, adds it to the inventory,
    // records the purchase price as an expense in the financials, and updates the product list model.
    private void addProduct() {
        JTextField nameField = new JTextField(10);
        JTextField purchasePriceField = new JTextField(10);
        JTextField sellingPriceField = new JTextField(10);

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel("Product Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Purchase Price:"));
        panel.add(purchasePriceField);
        panel.add(new JLabel("Selling Price:"));
        panel.add(sellingPriceField);

        int result = JOptionPane.showConfirmDialog(null, panel, "Add New Product",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            String name = nameField.getText();
            double purchasePrice = Double.parseDouble(purchasePriceField.getText());
            double sellingPrice = Double.parseDouble(sellingPriceField.getText());
            Product newProduct = new Product(name, purchasePrice, sellingPrice, true);
            inventory.addProduct(newProduct);
            financials.recordExpense(purchasePrice);
            productListModel.addElement(newProduct);
        }
    }


    // MODIFIES: this, inventory, financials, productListModel
    // EFFECTS: Records a sale of the specified product with the given selling price and payment method,
    // marks the product as sold in the inventory, updates the financials,
    // and removes the product from the product list model.
    @SuppressWarnings("methodlength")
    private void recordSale() {
        JTextField productIdField = new JTextField(10);
        JTextField sellingPriceField = new JTextField(10);
        JComboBox<String> paymentMethodBox = new JComboBox<>(new String[]{"Cash", "E-Transfer"});

        JPanel panel = new JPanel(new GridLayout(0, 1));
        panel.add(new JLabel("Product ID:"));
        panel.add(productIdField);
        panel.add(new JLabel("Selling Price:"));
        panel.add(sellingPriceField);
        panel.add(new JLabel("Payment Method:"));
        panel.add(paymentMethodBox);

        int result = JOptionPane.showConfirmDialog(null, panel, "Record Sale",
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (result == JOptionPane.OK_OPTION) {
            int productId = Integer.parseInt(productIdField.getText());
            double sellingPrice = Double.parseDouble(sellingPriceField.getText());
            String paymentMethod = (String) paymentMethodBox.getSelectedItem();

            Product product = inventory.findProductById(productId);
            if (product != null && product.isAvailable()) {
                Sale sale = new Sale(product, sellingPrice, paymentMethod);
                inventory.sellProduct(productId);
                financials.recordSale(sale, product.getPurchasePrice());
                productListModel.removeElement(product);
            } else {
                JOptionPane.showMessageDialog(this, "Product not found or already sold.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }



    // EFFECTS: Displays a list of all products in the inventory in a message dialog.
    private void viewInventory() {
        StringBuilder inventoryList = new StringBuilder();
        for (Product product : inventory.getAllProducts()) {
            inventoryList.append(product).append("\n");
        }

        JOptionPane.showMessageDialog(this, inventoryList.toString(), "Inventory", JOptionPane.INFORMATION_MESSAGE);
    }


    // EFFECTS: Displays the financial summary including total earnings, expenses, and profit in a message dialog.
    private void viewFinancialSummary() {
        String financialSummary = financials.getFinancialSummary();
        JOptionPane.showMessageDialog(this, financialSummary, "Financial Summary", JOptionPane.INFORMATION_MESSAGE);
    }

    // REQUIRES: A valid file path to be selected by the user
    // MODIFIES: this, inventory, financials, productListModel
    // EFFECTS: Loads the inventory and financials data from the selected file, updates the product list model,
    // and displays a success message. If an error occurs, displays an error message.
    private void loadInventory() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showOpenDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = fileChooser.getSelectedFile().getPath();
            jsonReader = new JsonReader(filePath);
            try {
                jsonReader.read(inventory, financials);
                productListModel.clear();
                for (Product product : inventory.getAllProducts()) {
                    productListModel.addElement(product);
                }
                JOptionPane.showMessageDialog(this, "Inventory loaded successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Failed to load inventory from file: "
                        + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    // REQUIRES: A valid file path to be selected by the user
    // MODIFIES: none (writes data to a file)
    // EFFECTS: Saves the current inventory and financials data to the selected file and displays a success message.
    // If an error occurs, displays an error message.
    private void saveInventory() {
        JFileChooser fileChooser = new JFileChooser();
        int result = fileChooser.showSaveDialog(this);
        if (result == JFileChooser.APPROVE_OPTION) {
            String filePath = fileChooser.getSelectedFile().getPath();
            jsonWriter = new JsonWriter(filePath);
            try {
                jsonWriter.open();
                jsonWriter.write(inventory, financials);
                jsonWriter.close();
                JOptionPane.showMessageDialog(this, "Inventory saved successfully!",
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (FileNotFoundException e) {
                JOptionPane.showMessageDialog(this, "Failed to save inventory to file: "
                        + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new BusinessTrackerGUI().setVisible(true));
    }

}
