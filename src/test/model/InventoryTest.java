package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest {
    private Inventory inventory;
    private Product product1;
    private Product product2;

    @BeforeEach
    void setUp() {
        inventory = new Inventory();
        product1 = new Product("Test Product 1", 50.0, 75.0, true);
        product2 = new Product("Test Product 2", 60.0, 90.0, true);
        inventory.addProduct(product1);
        inventory.addProduct(product2);
    }

    @Test
    void testAddProduct() {
        Product product3 = new Product("Test Product 3", 70.0,100, true);
        inventory.addProduct(product3);
        assertEquals(3, inventory.getAllProducts().size());
    }

    @Test
    void testFindProductId() {
        Product foundProduct = inventory.findProductById(product1.getId());
        assertNotNull(foundProduct);
        assertEquals(product1.getName(), foundProduct.getName());
    }

    @Test
    void testSellProduct() {
        assertTrue(inventory.sellProduct(product1.getId()));
        assertFalse(product1.isAvailable());
    }

    @Test
    void testGetAvailableProducts() {
        inventory.sellProduct(product1.getId());
        List<Product> availableProducts = inventory.getAvailableProducts();
        assertEquals(1, availableProducts.size());
        assertTrue(availableProducts.contains(product2));
    }

    @Test
    void testGetSoldProducts() {
        inventory.sellProduct(product1.getId());
        List<Product> soldProducts = inventory.getSoldProducts();
        assertEquals(1, soldProducts.size());
        assertTrue(soldProducts.contains(product1));
    }

    @Test
    void testRemoveProductById() {
        assertTrue(inventory.removeProductById(product1.getId()));
        assertEquals(1, inventory.getAllProducts().size());
        assertNull(inventory.findProductById(product1.getId()));
    }
}
