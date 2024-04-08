package ui;

import model.Financials;
import model.Inventory;
import model.Product;
import model.Sale;
import persistence.JsonReader;
import persistence.JsonWriter;
import model.Event;
import model.EventLog;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Scanner;

// represents BusinessTrackerApp application
public class BusinessTrackerApp {
    private static final String JSON_STORE = "./data/businessTrackerApp.json";
    private Scanner scanner;
    private Inventory inventory;
    private Financials financials;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    public BusinessTrackerApp() {
        scanner = new Scanner(System.in);
        inventory = new Inventory();
        financials = new Financials();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        runBusinessTrackerApp();
    }

    //EFFECTS: Main loop of the application, displays options and processes user input until the user exits.
    // runs the application
    private void runBusinessTrackerApp() {
        System.out.println("Welcome to Business Tracker App!");
        boolean keepRunning = true;
        String command;

        while (keepRunning) {
            displayMenu();
            command = scanner.next();
            command = command.toLowerCase();

            if (command.equals("q")) {
                printEventsOnQuit();
                keepRunning = false;
            } else if (command.equals("s")) {
                saveData();
            } else if (command.equals("l")) {
                loadData();
            } else {
                processCommand(command);
            }
        }

        System.out.println("Exiting Business Tracker App...");
    }


    // EFFECTS: Displays the menu options to the user.
    private void displayMenu() {
        System.out.println("\nSelect from:");
        System.out.println("1 - Add a product");
        System.out.println("2 - Record a sale");
        System.out.println("3 - View inventory");
        System.out.println("4 - View financial summary");
        System.out.println("s - Save data to file");
        System.out.println("l - Load data from file");
        System.out.println("q - Quit");
        System.out.print("Enter option: ");
    }

    private void processCommand(String command) {
        switch (command) {
            case "1":
                addProduct();
                break;
            case "2":
                recordSale();
                break;
            case "3":
                viewInventory();
                break;
            case "4":
                viewFinancialSummary();
                break;
            default:
                System.out.println("Invalid option, please try again.");
                break;
        }
    }


    //MODIFIES: this.inventory, this.financials
    //EFFECTS: Prompts user to add a product, updates inventory and financial records accordingly.
    private void addProduct() {
        System.out.print("Enter product name: ");
        String name = scanner.next();
        System.out.print("Enter purchase price: ");
        double purchasePrice = scanner.nextDouble();
        System.out.print("Enter selling price: ");
        double sellingPrice = scanner.nextDouble();
        Product product = new Product(name, purchasePrice, sellingPrice, true);
        inventory.addProduct(product);
        financials.recordExpense(purchasePrice);
        System.out.println("Product added successfully.");
    }

    //MODIFIES: this.inventory, this.financials
    //EFFECTS: Prompts user to record a sale, updates inventory and financial records accordingly.
    private void recordSale() {
        System.out.print("Enter product ID: ");
        int productId = scanner.nextInt();
        Product product = inventory.findProductById(productId);
        if (product != null && product.isAvailable()) {
            System.out.print("Enter selling price: ");
            double sellingPrice = scanner.nextDouble();
            Sale sale = new Sale(product, sellingPrice, "cash");
            inventory.sellProduct(productId);
            financials.recordSale(sale, product.getPurchasePrice());
            System.out.println("Sale recorded successfully.");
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

    private void saveData() {
        try {
            jsonWriter.open();
            jsonWriter.write(inventory, financials);
            jsonWriter.close();
            System.out.println("Data saved to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    private void loadData() {
        try {
            jsonReader.read(inventory, financials);
            System.out.println("Data loaded from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    private void printEventsOnQuit() {
        System.out.println("\nEvents logged:");
        for (Event event : EventLog.getInstance()) {
            System.out.println(event);
        }
    }

    public static void main(String[] args) {
        new BusinessTrackerApp();
    }
}
