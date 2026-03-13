package model;
public class Transaction {

    private String type;
    private String stockSymbol;
    private int quantity;

    public Transaction(String type, String stockSymbol, int quantity) {
        this.type = type;
        this.stockSymbol = stockSymbol;
        this.quantity = quantity;
    }

    public void display() {
        System.out.println(type + " | " + stockSymbol + " | Quantity: " + quantity);
    }
}