package Assignment_10.store;

import java.util.*;

public class CartMain {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        giveIntro();

        Inventory inventory = buildInventory();
        System.out.println("The inventory of the shop:\n" + inventory);

        Cart cart = new Cart();
        fillCart(inventory, cart);
        printCart(cart);
        removeItem(inventory, cart, console);
        printCart(cart);
        console.close();
    }

    public static void giveIntro() {
        System.out.println("This program fills a shopping cart with products of a shop.");
        System.out.println("The shop keeps its products in a list, and the cart keeps them in a map.\n");
    }

    public static Inventory buildInventory() {
        Inventory inv = new Inventory();
        inv.add(new Product("Milk", 3.00, 10));
        inv.add(new Product("Bread", 2.50, 0));
        inv.add(new Product("Apple", 0.50, 20));
        inv.add(new Product("Cheese", 4.25, 5));
        inv.add(new Product("Rice", 1.75, 3));
        inv.add(new Product("Soap", 2.20, 6));
        return inv;
    }

    public static void fillCart(Inventory inventory, Cart cart) {
            String[] names = {"Milk", "Bread", "Apple", "Milk", "Pizza", "Rice", "Cheese", "Apple"};
            int[] amounts = {2, 1, 2, 1, 1, 4, 1, 4};
            for (int i = 0; i < names.length; i++) {
                Product p = inventory.find(names[i]);
                if (p == null) {
                    System.out.println("Sorry, we do not sell " + names[i] + ".");
                } else if (!cart.add(p, amounts[i])) {
                    System.out.println("Sorry, we only have " + p.getStock() + " " + p.getName() + " in stock. ");
                }
            }
            System.out.println();
        }

        public static void printCart(Cart cart) {
            System.out.println("Your cart:");
            cart.printReceipt();
            System.out.printf("Total for %d items: $%.2f%n%n", cart.itemCount(), cart.getTotal());
        }

        public static void removeItem(Inventory inventory, Cart cart, Scanner console) {
            System.out.print("Remove which item? ");
            String name = console.next();
            Product p = inventory.find(name);
            int removed = (p == null) ? 0 : cart.remove(p);
            if (removed > 0) {
                System.out.println("Removed " + removed + " " + p.getName() + ".");
            } else {
                System.out.println("There is no " + name + " in the cart.");
            }
            System.out.println("Milk in the cart: " + cart.quantityOf(inventory.find("Milk")) + "\n");
    }
}
