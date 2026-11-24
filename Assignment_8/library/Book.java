package Assignment_8.library;

public class Book extends LibraryItem {
    private String author;

    public Book(String title, int totalCopies, int checkedOut, String author) {
        super(title, totalCopies, checkedOut);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }
    
    @Override 
    public String getType() {
        return "Book";
    }

    @Override
    public int getLoanDays() {
        return 21;
    }
    
    @Override
    public double getDailyFine() {
        return 0.25;
    }

    @Override 
    public String toString() {
        return super.toString() + " (by " + author + ")";
    }
}