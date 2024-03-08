package persistence;

import model.Financials;
import model.Inventory;
import model.Product;
import model.Sale;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class JsonWriterTest extends JsonTest {
    private static final String TEST_FILE = "./data/testWriter.json";
    private JsonWriter writer;

    @BeforeEach
    void setUp() {
        writer = new JsonWriter(TEST_FILE);
    }

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/\0invalid.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
        }
    }

    @Test
    void testWriterGeneralData() {
        try {
            Inventory inventory = new Inventory();
            Financials financials = new Financials();

            Product product1 = new Product("Test Product 1", 20.0, 40.0, true);
            Product product2 = new Product("Test Product 2", 15.0, 30.0, false);
            inventory.addProduct(product1);
            inventory.addProduct(product2);

            Sale sale = new Sale(product2, 30.0, "cash");
            financials.recordSale(sale, product2.getPurchasePrice());

            writer.open();
            writer.write(inventory, financials);
            writer.close();

            JsonReader reader = new JsonReader(TEST_FILE);
            reader.read(inventory, financials);
            assertEquals(2, inventory.getAllProducts().size());
            checkProduct(1, "Test Product 1", 20.0, 40.0, true, inventory.getAllProducts().get(0));
            checkProduct(2, "Test Product 2", 15.0, 30.0, false, inventory.getAllProducts().get(1));

            assertEquals(1, financials.getAllSales().size());
            checkSale(inventory.getAllProducts().get(1), 30.0, "cash", financials.getAllSales().get(0));

            assertEquals(30.0, financials.getTotalEarnings());
            assertEquals(15.0, financials.getTotalExpenses());
            assertEquals(15.0, financials.getTotalProfit());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
