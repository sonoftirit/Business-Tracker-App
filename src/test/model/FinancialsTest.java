package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FinancialsTest {

    private Financials financials;
    private Product product;

    @BeforeEach
    void setUp() {
        financials = new Financials();
        product = new Product("Test Product", 50.0, 75.0, true);
    }

    @Test
    void testRecordSale() {
        Sale sale = new Sale(product, 75.0, "cash");
        financials.recordSale(sale, product.getPurchasePrice());
        assertEquals(75.0, financials.getTotalEarnings());
        assertEquals(25.0, financials.getTotalProfit());
    }

    @Test
    void testRecordExpense() {
        financials.recordExpense(30.0);
        assertEquals(30.0, financials.getTotalExpenses());
    }


    @Test
    void testGetFinancialSummary() {
        Sale sale = new Sale(product, 75.0, "cash");
        financials.recordSale(sale, product.getPurchasePrice());
        financials.recordExpense(30.0);

        String expectedSummary = "Financial Summary:\n" +
                "Total Earnings: $75.00\n" +
                "Total Expenses: $30.00\n" +
                "Total Profit: $25.00\n" +
                "Current Balance: $45.00";

        assertEquals(expectedSummary, financials.getFinancialSummary());
    }

    @Test
    void testGetAllSale() {
        Sale sale = new Sale(product, 75.0, "cash");
        financials.recordSale(sale, product.getPurchasePrice());
        assertEquals(1, financials.getAllSales().size());
        assertEquals(sale, financials.getAllSales().get(0));
    }

    @Test
    void getCurrentBalance() {
        // Simulate recording a sale
        Sale sale = new Sale(product, 75.0, "cash");
        financials.recordSale(sale, product.getPurchasePrice());

        // Simulate recording an expense
        financials.recordExpense(30.0);

        // The expected current balance is the total earnings minus total expenses
        double expectedBalance = 75.0 - 30.0; // Selling price of the product minus the recorded expense
        assertEquals(expectedBalance, financials.getCurrentBalance());
    }

    @Test
    void getCurrentBalanceWithMultipleSalesAndExpenses() {
        financials.recordSale(new Sale(product, 75.0, "cash"), product.getPurchasePrice());
        financials.recordSale(new Sale(product, 85.0, "cash"), product.getPurchasePrice());

        financials.recordExpense(20.0);
        financials.recordExpense(10.0);

        double expectedBalance = (75.0 + 85.0) - (20.0 + 10.0);
        assertEquals(expectedBalance, financials.getCurrentBalance());
    }

    @Test
    void getTotalProfitWithNoSales() {
        assertEquals(0.0, financials.getTotalProfit());
    }

    @Test
    void testTotalExpensesWithNoExpensesRecorded() {
        assertEquals(0.0, financials.getTotalExpenses());
    }
}
