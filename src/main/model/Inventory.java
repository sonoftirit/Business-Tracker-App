package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;


import java.util.ArrayList;
import java.util.List;


public class Inventory implements Writable {
    private List<Product> products;

    // CONSTRUCTS an empty list for inventory
    public Inventory() {
        this.products = new ArrayList<>();
    }

    //REQUIRES: product is not null
    //MODIFIES: this
    //EFFECTS: Adds the given product to the inventory.
    public void addProduct(Product product) {
        products.add(product);
        EventLog.getInstance().logEvent(new Event("Added product: " + product.getName()));
    }

    // EFFECTS: Returns the product with the given productId if it exists in the inventory;
     //otherwise, returns null.
    public Product findProductById(int productId) {
        for (Product product : products) {
            if (product.getId() == productId) {
                return product;
            }
        }
        return null;
    }

    //REQUIRES: productId corresponds to a product in the inventory
    //MODIFIES: this
    //EFFECTS: If the product is available, marks it as sold (not available) and returns true.
    //Otherwise, returns false.
    public boolean sellProduct(int productId) {
        Product product = findProductById(productId);
        if (product != null && product.isAvailable()) {
            product.sellProduct();
            return true;
        }
        return false;
    }


    //EFFECTS: Returns a list of all available products in the inventory.
    public List<Product> getAvailableProducts() {
        List<Product> availableProducts = new ArrayList<>();
        for (Product product : products) {
            if (product.isAvailable()) {
                availableProducts.add(product);
            }
        }
        return availableProducts;
    }

    // EFFECTS: Returns a list of all products in the inventory.
    public List<Product> getAllProducts() {
        return new ArrayList<>(products);
    }

    //EFFECTS: Returns a list of all sold (not available) products in the inventory.
    public List<Product> getSoldProducts() {
        List<Product> soldProducts = new ArrayList<>();
        for (Product product : products) {
            if (!product.isAvailable()) {
                soldProducts.add(product);
            }
        }
        return soldProducts;
    }

    //REQUIRES: id corresponds to a product in the inventory
    //MODIFIES: this
    //EFFECTS: Removes the product with the given id from the inventory if it exists and returns true;
    //otherwise, returns false.
    public boolean removeProductById(int id) {
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            if (product.getId() == id) {
                products.remove(i);
                return true;
            }
        }
        return false;

    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray productsArray = new JSONArray();
        for (Product product : products) {
            productsArray.put(product.toJson());
        }
        json.put("products", productsArray);
        return json;
    }


}
