package ui;

import model.*;

import java.util.Scanner;

import java.util.Scanner;

// BusinessTrackerApp
public class BusinessTrackerApp {
    private Inventory inventory;
    private Financials financials;
    private Scanner scanner;

    public BusinessTrackerApp() {
        inventory = new Inventory();
        financials = new Financials();
        scanner = new Scanner(System.in);
    }

    //EFFECTS: Main loop of the application, displays options and processes user input until the user exits.
    // runs the application
    public void run() {
        System.out.println("Welcome to Business Tracker App!");

        boolean keepRunning = true;
        while (keepRunning) {
            displayOptions();

            int option = scanner.nextInt();
            scanner.nextLine();

            if (option == 1) {
                addProduct();
            } else if (option == 2) {
                recordSale();
            } else if (option == 3) {
                viewInventory();
            } else if (option == 4) {
                viewFinancialSummary();
            } else if (option == 5) {
                keepRunning = false;
                System.out.println("Exiting Business Tracker App...");
            } else {
                System.out.println("Invalid option, please try again.");
            }
        }
    }

   // EFFECTS: Displays the menu options to the user.
    private void displayOptions() {
        System.out.println("\nOptions:");
        System.out.println("1 - Add a product");
        System.out.println("2 - Record a sale");
        System.out.println("3 - View inventory");
        System.out.println("4 - View financial summary");
        System.out.println("5 - Exit");
        System.out.print("Enter option: ");
    }

    //MODIFIES: this.inventory, this.financials
    //EFFECTS: Prompts user to add a product, updates inventory and financial records accordingly.
    private void addProduct() {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine();

        System.out.print("Enter purchase price: ");
        double purchasePrice = scanner.nextDouble();

        System.out.print("Enter selling price: ");
        double sellingPrice = scanner.nextDouble();
        scanner.nextLine(); // Consume newline

        Product product = new Product(name, purchasePrice, sellingPrice, true);
        inventory.addProduct(product);
        financials.recordExpense(purchasePrice);
        System.out.println("Product added successfully.");

        viewInventory();
    }

    //MODIFIES: this.inventory, this.financials
    //EFFECTS: Prompts user to record a sale, updates inventory and financial records accordingly.
    private void recordSale() {
        System.out.print("Enter product ID: ");
        int productId = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        Product product = inventory.findProductById(productId);
        if (product != null && product.isAvailable()) {
            System.out.print("Enter selling price: ");
            double sellingPrice = scanner.nextDouble();
            scanner.nextLine();

            Sale sale = new Sale(product, sellingPrice, "cash");
            financials.recordSale(sale, product.getPurchasePrice());
            System.out.println("Sale recorded successfully.");

            viewFinancialSummary();
        } else {
            System.out.println("Product not found or is not available.");
        }
    }

    //EFFECTS: Displays all available products in the inventory.
    private void viewInventory() {
        System.out.println("Available Products:");
        for (Product product : inventory.getAvailableProducts()) {
            System.out.println(product);
        }
    }

    //EFFECTS: Displays a summary of financial records.
    private void viewFinancialSummary() {
        System.out.println(financials.getFinancialSummary());
    }
}




