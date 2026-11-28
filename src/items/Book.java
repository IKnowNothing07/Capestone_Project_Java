package items;

public class Book extends LibraryItem implements Borrowable {
    private String author;

    public Book(String id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    @Override
    public String getType() { return "Book"; }

    @Override
    public int getFinePerDay() { return 2; }   // check the rate in your assignment spec
}