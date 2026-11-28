package Assignment_10.store;

import java.util.*;

public class Cart {
    private Map<Product, Integer> items = new TreeMap<>();

    public boolean add(Product product, int quantity) {
        int total = items.getOrDefault(product, 0) + quantity;
        if (total > product.getStock()) return false;
        items.put(product, total);
        return true;
    }

    public int quantityOf(Product product) {
        return items.getOrDefault(product, 0);
    }

    public int remove(Product product) {
        Integer old = items.remove(product);
        return old == null ? 0 : old;
    }

    public int itemCount() {
        int count = 0;
        for (int qty : items.values()) count += qty;
        return count;
    }

    public double getTotal() {
        double total = 0;
        for (Product p : items.keySet()) total += items.get(p) * p.getPrice();
        return total;
    }

    public void printReceipt() {
        for (Map.Entry<Product, Integer> e : items.entrySet()) {
            Product p = e.getKey();
            int qty = e.getValue();
            System.out.printf("%-8s %2d x $%.2f = $%6.2f%n", p.getName(), qty, p.getPrice(), qty * p.getPrice());
        }
    }
}