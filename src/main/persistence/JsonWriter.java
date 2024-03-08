package persistence;

import model.Financials;
import model.Inventory;
import model.Product;
import org.json.JSONObject;

import java.io.*;

public class JsonWriter {
    private static final int TAB = 4;
    private PrintWriter writer;
    private String destination;

    // EFFECTS; constructs writer to write to destination file
    public JsonWriter(String destination) {
        this.destination = destination;
    }

    // MODIFIES; this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file
    // cannot be opened for writing
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));
    }

    //MODIFIES: this
    //EFFECTS: writes JSON representation of inventory and financial
    public void write(Inventory inventory, Financials financials) {
        JSONObject json = new JSONObject();
        json.put("inventory", inventory.toJson());
        json.put("financials", financials.toJson());
        saveToFile(json.toString(TAB));
    }

    //MODIFIES: this
    //EFFECTS; closes the writer
    public void close() {
        writer.close();
    }

    //MODIFIES: this
    //EFFECTS: writes string to file
    private void saveToFile(String json) {
        writer.print(json);
    }


}
