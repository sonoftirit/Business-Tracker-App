package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductClassTest {
    private Product product;

    //initialize a product object each test
    @BeforeEach
    void setUp() {
        product = new Product("Example Product", 100.0,150.0, true);
    }

    @Test
    void testConstructor() {
        assertEquals("Example Product", product.getName());
        assertEquals(100.0, product.getPurchasePrice());
        assertEquals(150.0, product.getSellingPrice());
        assertTrue(product.isAvailable());
    }

    @Test
    void testSetAvailable() {
        product.setAvailable(false);
        assertFalse(product.isAvailable());
    }

    @Test
    void testSellProduct() {
        product.sellProduct();
        assertFalse(product.isAvailable());
    }

    @Test
    void testSetName() {
        product.setName("New Name");
        assertEquals("New Name", product.getName());
    }

    @Test
    void testSetPurchasePrice() {
        product.setPurchasePrice(120.0);
        assertEquals(120.0, product.getPurchasePrice());
    }

    @Test
    void testSetSellingPrice() {
        product.setSellingPrice(200.0);
        assertEquals(200.0, product.getSellingPrice());
    }

    @Test
    void testToString() {
        String expected = "Product{" +
                "id=29" + // Assuming this is the first product created in the test environment
                ", name='Example Product'" +
                ", purchasePrice=100.0" +
                ", sellingPrice=150.0" +
                ", isAvailable=Available}";
        assertEquals(expected, product.toString());
    }



}