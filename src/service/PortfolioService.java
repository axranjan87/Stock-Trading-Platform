package service;

import model.User;
import model.Stock;

public class PortfolioService {

    public void buyStock(User user, Stock stock, int qty) {

        double cost = stock.getPrice() * qty;

        if (user.getBalance() >= cost) {

            user.updateBalance(-cost);
            user.addStock(stock.getSymbol(), qty);

            System.out.println("Stock purchased successfully.");

        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public void sellStock(User user, Stock stock, int qty) {

        if (user.getPortfolio().containsKey(stock.getSymbol())
                && user.getPortfolio().get(stock.getSymbol()) >= qty) {

            user.removeStock(stock.getSymbol(), qty);
            user.updateBalance(stock.getPrice() * qty);

            System.out.println("Stock sold successfully.");

        } else {
            System.out.println("Not enough shares.");
        }
    }

    public void showPortfolio(User user) {

        System.out.println("\nPortfolio:");

        for (String stock : user.getPortfolio().keySet()) {
            System.out.println(stock + " : " + user.getPortfolio().get(stock) + " shares");
        }

        System.out.println("Balance: $" + user.getBalance());
    }
}