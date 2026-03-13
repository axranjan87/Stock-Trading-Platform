package service;

import java.util.HashMap;
import model.Stock;

public class MarketService {

    private HashMap<String, Stock> market = new HashMap<>();

    public MarketService() {

        market.put("AAPL", new Stock("AAPL", 150));
        market.put("TSLA", new Stock("TSLA", 700));
        market.put("GOOG", new Stock("GOOG", 2800));
    }

    public void displayMarket() {

        System.out.println("\nMarket Data:");

        for (Stock stock : market.values()) {
            System.out.println(stock.getSymbol() + " : $" + stock.getPrice());
        }
    }

    public Stock getStock(String symbol) {
        return market.get(symbol);
    }
}