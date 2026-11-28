package Assignment_10.store;

import java.util.*;

public class Inventory {
    private ArrayList<Product> products = new ArrayList<>();

    public void add (Product product) { products.add(product); }
    public int size() { return products.size(); }

    public Product find(String name) {
        for (Product p : products) {
            if (p.getName().equalsIgnoreCase(name)) return p;
        }
        return null;
    }

    public String toString() {
        String result = "";
        for (Product p : products) result += " " + p + "\n";
        return result;
    }
}
