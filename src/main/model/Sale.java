package model;

import org.json.JSONObject;
import persistence.Writable;

public class Sale implements Writable {
    private Product product;
    private double sellingPrice;
    private String paymentMethod;


    // REQUIRES: product is not null, sellingPrice > 0, and paymentMethod is not null or empty.
    // MODIFIES: this, product
    // EFFECTS: Constructs a new sale with the specified product, selling price, and payment method.
    // Marks the product as not available for sale.
    public Sale(Product product, double sellingPrice, String paymentMethod) {
        this.product = product;
        this.sellingPrice = sellingPrice;
        this.paymentMethod = paymentMethod;

        this.product.setAvailable(false);
    }


    //EFFECTS: Returns the product involved in this sale.
    public Product getProduct() {
        return product;
    }

    //EFFECTS: Returns the selling price of the product in this sale.
    public double getSellingPrice() {
        return sellingPrice;
    }

    //EFFECTS: Returns the payment method used for this sale.
    public String getPaymentMethod() {
        return paymentMethod;
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("product", product.toJson());
        json.put("sellingPrice", sellingPrice);
        json.put("paymentMethod", paymentMethod);
        return json;
    }

}