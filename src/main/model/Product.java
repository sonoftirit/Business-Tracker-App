package model;

import org.json.JSONObject;
import persistence.Writable;


public class Product implements Writable {
    private static int nextProductId = 1; // Tracks the next available product ID automatically
    private int id;   // Unique identifier for each product
    private String name;  // Name of the product
    private double purchasePrice;   // Cost to purchase the product
    private double sellingPrice;    // Price at which the product is sold
    private boolean isAvailable;    // Availability status of the product

    //Constructor
    //REQUIRES: name is not null and not empty, purchasePrice >= 0, sellingPrice >= 0.
    //MODIFIES: this
    //EFFECTS: Constructs a new Product with a unique ID, specified name, purchase price, and selling price.
    //The availability is set based on the isAvailable parameter, which should typically be true for new products.
    public Product(String name, double purchasePrice, double sellingPrice, boolean isAvailable) {
        this.id = nextProductId++;
        this.name = name;
        this.purchasePrice = purchasePrice;
        this.sellingPrice = sellingPrice;
        this.isAvailable = true;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    public boolean isAvailable() {
        return isAvailable;
    }


    //MODIFIES: this
    //EFFECTS: Sets the availability of the product to the specified value.
    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    // MODIFIES: this
    // EFFECTS: Marks the product as not available (sold).
    public void sellProduct() {
        isAvailable = false;
    }


    //MODIFIES: this
    //EFFECTS: Sets the name of the product to the specified value.
    public void setName(String name) {
        this.name = name;
    }

    //REQUIRES: purchasePrice >= 0
    //MODIFIES: this
    //EFFECTS: Sets the purchase price of the product to the specified value.
    public void setPurchasePrice(double purchasePrice) {
        this.purchasePrice = purchasePrice;
    }

    //REQUIRES: sellingPrice >= 0
    //MODIFIES: this
    //EFFECTS: Sets the selling price of the product to the specified value.
    public void setSellingPrice(double sellingPrice) {
        this.sellingPrice = sellingPrice;
    }

    //EFFECTS: Returns a string representation of the product including its id, name, purchase price,
    //selling price, and availability status.
    @Override
    public String toString() {
        return "Product{"
                + "id=" + id
                + ", name='" + name + '\''
                + ", purchasePrice=" + purchasePrice
                + ", sellingPrice=" + sellingPrice
                + ", isAvailable=" + (isAvailable ? "Available" : "Not Available")
                + '}';
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("id", id);
        json.put("name", name);
        json.put("purchasePrice", purchasePrice);
        json.put("sellingPrice", sellingPrice);
        json.put("isAvailable", isAvailable);
        return json;
    }
}
