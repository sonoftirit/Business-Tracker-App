package model;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

import java.util.ArrayList;
import java.util.List;

// represents an financial part of the app having Earnings, Expenses and Profit in (Dollars)
public class Financials implements Writable {
    private List<Sale> sales;
    private double totalEarnings; // total Earnings that earned
    private double totalExpenses; // total spendings on products
    private double totalProfit;  // Profit that has been made


    // EFFECTS; constructs list to list all the transactions, total earnings,
    // total expenses, total profit starting and initlazing with 0 dollars.
    public Financials() {
        this.sales = new ArrayList<>();
        this.totalEarnings = 0;
        this.totalExpenses = 0;
        this.totalProfit = 0;
    }

    // REQUIRES: sale is not null and purchasePrice >= 0
    // MODIFIES: this
    // EFFECTS: Adds the sale to the list of sales, updates totalEarnings by adding the selling price from the sale,
    //calculates and adds the profit (selling price - purchase price) to totalProfit.
    public void recordSale(Sale sale, double purchasePrice) {
        sales.add(sale);
        totalEarnings += sale.getSellingPrice();
        double profit = sale.getSellingPrice() - purchasePrice;
        totalProfit += profit;
        EventLog.getInstance().logEvent(new Event("Sale recorded: " + sale.getProduct().getName()
                + ", Amount: " + sale.getSellingPrice() + ", Payment Method: " + sale.getPaymentMethod()));
    }

    public void recordExpense(double amount) {
        totalExpenses += amount;
    }

    public double getTotalEarnings() {
        return totalEarnings;
    }

    public double getTotalExpenses() {
        return totalExpenses;
    }

    public double getCurrentBalance() {
        return totalEarnings - totalExpenses;
    }

    public List<Sale> getAllSales() {
        return new ArrayList<>(sales);
    }

    public double getTotalProfit() {
        return totalProfit;
    }

    //EFFECTS: Returns a formatted string summarizing the financial status, including total earnings, expenses,
    //profit, and current balance.

    public String getFinancialSummary() {
        return "Financial Summary:\n"
                + "Total Earnings: $" + String.format("%.2f", totalEarnings) + "\n"
                + "Total Expenses: $" + String.format("%.2f", totalExpenses) + "\n"
                + "Total Profit: $" + String.format("%.2f", totalProfit) + "\n"
                + "Current Balance: $" + String.format("%.2f", getCurrentBalance());
    }

    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray salesArray = new JSONArray();
        for (Sale sale : sales) {
            salesArray.put(sale.toJson());
        }
        json.put("sales", salesArray);
        json.put("totalEarnings", totalEarnings);
        json.put("totalExpenses", totalExpenses);
        json.put("totalProfit", totalProfit);
        return json;
    }


}
