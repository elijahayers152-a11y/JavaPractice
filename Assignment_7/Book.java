package Assignment_7;

public class Book {
    private String title;
    private int total;
    private int checkedOut;

    public Book(String title, int total, int checkedOut) {
        this.title = title;
        this.total = total;
        this.checkedOut = checkedOut;
    }

    public String getTitle() {
        return this.title;
    }

    public int getAvailable() {
        return total - checkedOut;
    }

    @Override 
    public String toString() {
        return title + ": " + getAvailable() + " of " + total + " copies available";
    }
}
