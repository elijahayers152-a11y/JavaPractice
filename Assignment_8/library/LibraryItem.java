package Assignment_8.library;

public abstract class LibraryItem {
    private String title;
    private int totalCopies;
    private int checkedOut;

    public LibraryItem(String title, int totalCopies, int checkedOut) {
        this.title = title;
        this.totalCopies = totalCopies;
        this.checkedOut = checkedOut;
    }

    public String getTitle() {
        return title;
    }

    public int getAvailable() {
        return totalCopies - checkedOut;
    }

    public double getLateFee(int daysLate) {
        if (daysLate <= 0) {
            return 0.0;
        }
        return daysLate * getDailyFine();
    }

    public abstract String getType();
    public abstract int getLoanDays();
    public abstract double getDailyFine();

    @Override 
    public String toString() {
        return title + ": " + getAvailable() + " of " + totalCopies + " copies available";
    }
}
