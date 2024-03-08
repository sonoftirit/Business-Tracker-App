package persistence;

import model.Product;
import model.Sale;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTest {
    protected void checkProduct(int id, String name, double purchasePrice, double sellingPrice, boolean isAvailable, Product product) {
        assertEquals(id, product.getId());
        assertEquals(name, product.getName());
        assertEquals(purchasePrice, product.getPurchasePrice());
        assertEquals(sellingPrice, product.getSellingPrice());
        assertEquals(isAvailable, product.isAvailable());
    }

    protected void checkSale(Product expectedProduct, double sellingPrice, String paymentMethod, Sale sale) {
        assertEquals(expectedProduct.getId(), sale.getProduct().getId());
        assertEquals(sellingPrice, sale.getSellingPrice());
        assertEquals(paymentMethod, sale.getPaymentMethod());
    }
}
