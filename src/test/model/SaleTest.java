package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SaleTest {
    private Product product;
    private Sale sale;
    private final double sellingPrice = 75.0;
    private final String paymentMethod = "cash";

    @BeforeEach
    void setUp() {
        product = new Product("Test Product", 50.0, sellingPrice, true);
        sale = new Sale(product, sellingPrice, paymentMethod);
    }

    @Test
    void testConStructAndGetterMethods() {
        assertEquals(product, sale.getProduct());
        assertEquals(sellingPrice, sale.getSellingPrice());
        assertEquals(paymentMethod, sale.getPaymentMethod());
    }

    @Test
    void testProductAvailabilityAfterSale() {
        assertFalse(product.isAvailable());
    }
}
