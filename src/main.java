import java.util.Scanner;

import model.User;
import model.Stock;
import service.MarketService;
import service.PortfolioService;

public class main {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);

        MarketService market = new MarketService();
        PortfolioService portfolio = new PortfolioService();

        User user = new User("Trader", 10000);

        while (true) {

            System.out.println("\n===== Stock Trading Platform =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    market.displayMarket();
                    break;

                case 2:

                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next().toUpperCase();

                    System.out.print("Enter quantity: ");
                    int buyQty = sc.nextInt();

                    Stock buyStock = market.getStock(buySymbol);

                    if (buyStock != null) {
                        portfolio.buyStock(user, buyStock, buyQty);
                    } else {
                        System.out.println("Stock not found.");
                    }

                    break;

                case 3:

                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next().toUpperCase();

                    System.out.print("Enter quantity: ");
                    int sellQty = sc.nextInt();

                    Stock sellStock = market.getStock(sellSymbol);

                    if (sellStock != null) {
                        portfolio.sellStock(user, sellStock, sellQty);
                    } else {
                        System.out.println("Stock not found.");
                    }

                    break;

                case 4:
                    portfolio.showPortfolio(user);
                    break;

                case 5:
                    System.out.println("Thank you for using the Stock Trading Platform.");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}