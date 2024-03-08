package persistence;

import model.Financials;
import model.Inventory;
import model.Product;
import model.Sale;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;


//represents a reader that reads businesstrackerapp from JSON data stored in file
public class JsonReader {
    private String source;

    //EFFECTS consructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    //EFFECTS reads businesstrackerapp from file and returs it;
    // throws ioexception if an error occurs reading data from file
    public void read(Inventory inventory, Financials financials) throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        parseInventory(inventory, jsonObject.getJSONObject("inventory"));
        parseFinancials(financials, jsonObject.getJSONObject("financials"));
    }

    // EFFECTS Reads the source file as a string
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    //EFFECTS Parses the inventory from the JSON object
    private void parseInventory(Inventory inventory, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("products");
        for (Object json : jsonArray) {
            JSONObject productJson = (JSONObject) json;
            Product product = new Product(
                    productJson.getString("name"),
                    productJson.getDouble("purchasePrice"),
                    productJson.getDouble("sellingPrice"),
                    productJson.getBoolean("isAvailable")
            );
            inventory.addProduct(product);
        }
    }

    // EFFECTS Parses the financials from the JSON object
    private void parseFinancials(Financials financials, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("sales");
        for (Object json : jsonArray) {
            JSONObject saleJson = (JSONObject) json;
            Sale sale = new Sale(
                    new Product(
                            saleJson.getJSONObject("product").getString("name"),
                            saleJson.getJSONObject("product").getDouble("purchasePrice"),
                            saleJson.getJSONObject("product").getDouble("sellingPrice"),
                            saleJson.getJSONObject("product").getBoolean("isAvailable")
                    ),
                    saleJson.getDouble("sellingPrice"),
                    saleJson.getString("paymentMethod")
            );
            financials.recordSale(sale, sale.getProduct().getPurchasePrice());
        }
    }

}
