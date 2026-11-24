package Assignment_4;

public class TransactionProcessor {
    public static void main(String[] args) {
        System.out.println("--- Test 1: Standard Valid Data ---");
        processTransactions(new double[]{50.0, 120.0, 200.0, 15.50});
        
        System.out.println("\n--- Test 2: Mixed Valid and Negative/Zero Data ---");
        processTransactions(new double[]{80.0, -10.0, 0.0, 150.0});

        System.out.println("\n--- Test 3: All Entries Invalid ---");
        processTransactions(new double[]{-5.0, 0.0, -100.0});
    }
// coordinates the pipeline logicfor a single test run

    public static void processTransactions(double[] transactions) {
        double total = 0;
        double max = 0;
        int validCount = 0;

        for (double amount : transactions) {
            if (amount <= 0) continue; // Skip invalid amounts

            validCount++;
            double finalPrice = applyDiscount(amount);
            total += finalPrice;
            if (finalPrice> max) max = finalPrice;

            System.out.printf("Processed Sale: $%.2f -> Final: $%.2f\n", amount, finalPrice);
        }
        if (validCount == 0) {
            System.out.println("No valid transactions found.");
        } else {
            System.out.printf("Total Revenue: $%.2f | Highest Sale: $%.2f\n", total, max);
        }
    }
// applies a simple 10% discount for purchases over $100.

    public static double applyDiscount(double amount) {
        return (amount > 100.0) ? amount * 0.90 : amount;
    }
}
