package Assignment_8.library;

public class Dvd extends LibraryItem {
    private int minutes;

    public Dvd(String title, int minutes, int totalCopies, int checkedOut){
        super(title, totalCopies, checkedOut);
        if (minutes < 0) {
            throw new IllegalArgumentException();
        }
        this.minutes = minutes;
    }

    public int getMinutes() {
        return minutes;
    }

    public String getType() {
        return "DVD";
    }

    public int getLoanDays() {
        return 7;
    }

    public double getDailyFine() {
        return 1.00;
    }

    public String toString() {
        return super.toString() + " (" + minutes + " min)";
    }
}
