package Lab_9;

public class Stock {
    private String symbol;
    protected double totalCost;

    public Stock(String symbol) {
        this.symbol = symbol;
        totalCost = 0.0;
    }

    public double getTotalCost() {
        return totalCost;
    }
}

class DividendStock extends Stock {
    private double dividends;

    public DividendStock(String symbol) {
        dividends = 0.0;
        super(symbol);
    }

    public double getProfit() {
        return dividends - totalCost;
    }
}
