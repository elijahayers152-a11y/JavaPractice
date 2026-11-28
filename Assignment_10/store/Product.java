package Assignment_10.store;

public class Product implements Comparable<Product> {
    private String name;
    private double price;
    private int stock;

    public Product(String name, double price, int stock) {
        this.name = name;
        this.price = price;
        this.stock = stock;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public int getStock() { return stock; }

    public int compareTo(Product other) {
        return name.compareTo(other.name);
    }

    public String toString() {
        return String.format("%s: $%.2f, %d in stock", name, price, stock);
    }
}
