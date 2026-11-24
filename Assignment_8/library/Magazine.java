package Assignment_8.library;

public class Magazine extends LibraryItem {
    private String issue;
    
    public Magazine(String title, String issue, int totalCopies, int checkedOut) {
        super(title, totalCopies, checkedOut);
        if (issue == null) {
            throw new NullPointerException();
        }
        this.issue = issue;
    }

    public String getIssue() {
        return issue;
    }

    public String getType() {
        return "Magazine";
    }
    
    public int getLoanDays() {
        return 7;
    }

    public double getDailyFine() {
        return 0.50;
    }

    public double getLateFee(int daysLate) {
        return super.getLateFee(daysLate - 3);
    }

    public String toString() {
        return super.toString() + " (issue " + issue + ")";
    }
}
