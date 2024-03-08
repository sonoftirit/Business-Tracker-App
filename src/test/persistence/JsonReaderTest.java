package persistence;

import model.Financials;
import model.Inventory;
import model.Product;
import model.Sale;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class JsonReaderTest extends JsonTest {
    private static final String TEST_FILE = "./data/testReaderGeneralData.json";
    private JsonReader reader;

    @BeforeEach
    void setUp() {
        reader = new JsonReader(TEST_FILE);
    }

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        assertThrows(IOException.class, () -> reader.read(new Inventory(), new Financials()));
    }

    @Test
    void testReaderGeneralData() {
        try {
            Inventory inventory = new Inventory();
            Financials financials = new Financials();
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
            fail("Couldn't read from file");
        }
    }
}
