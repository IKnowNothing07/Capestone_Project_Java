package items;
import core.Loan;

public abstract class LibraryItem {
    private String id;
    private String title;
    private Loan currentLoan;          // null when not on loan

    public LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
        this.currentLoan = null;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }

    public boolean isBorrowable() { return true; }   // ReferenceBook overrides this

    public boolean isOnLoan() { return currentLoan != null; }

    public void setCurrentLoan(Loan loan) { this.currentLoan = loan; }

    public abstract String getType();                // each subclass supplies its own

    public String getStatus() {
        if (!isBorrowable()) return "NOT_BORROWABLE";
        if (isOnLoan()) return "ON_LOAN|" + currentLoan.getMember().getId();
        return "AVAILABLE";
    }
}