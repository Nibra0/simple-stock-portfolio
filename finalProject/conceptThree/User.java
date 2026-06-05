package twentyfive.spring.oop.group1.finalProject.conceptThree;

import java.io.Serializable;
import java.util.*;

public class User implements Serializable {
    private final String username;
    private final String password;
    private boolean approved;
    private final Map<String, Integer> portfolio = new HashMap<>();

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.approved = false;
    }

    public boolean authenticate(String pw) {
        return password.equals(pw);
    }

    public String getUsername() {
        return username;
    }

    public boolean isApproved() {
        return approved;
    }

    public void approve() {
        this.approved = true;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public void addStock(String stockName, int qty) {
        portfolio.put(stockName, portfolio.getOrDefault(stockName, 0) + qty);
    }

    public void sellStock(String stockName, int qty) {
        if (portfolio.containsKey(stockName)) {
            int current = portfolio.get(stockName);
            if (current >= qty) {
                portfolio.put(stockName, current - qty);
                if (portfolio.get(stockName) == 0) portfolio.remove(stockName);
            } else {
                System.out.println("Not enough stock to sell.");
            }
        } else {
            System.out.println("You do not own this stock.");
        }
    }

    public void viewPortfolio(List<Stock> stockList) {
        if (portfolio.isEmpty()) {
            System.out.println("Portfolio is empty.");
            return;
        }

        double totalValue = 0.0;
        System.out.println("Your Portfolio:");
        for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {
            String stockName = entry.getKey();
            int quantity = entry.getValue();
            double price = 0.0;
            for (Stock stock : stockList) {
                if (stock.getName().equalsIgnoreCase(stockName)) {
                    price = stock.getPrice();
                    break;
                }
            }
            double value = quantity * price;
            totalValue += value;
            System.out.printf("- %s: %d shares @ $%.2f = $%.2f\n", stockName, quantity, price, value);
        }
        System.out.printf("Total Portfolio Value: $%.2f\n", totalValue);
    }
}
