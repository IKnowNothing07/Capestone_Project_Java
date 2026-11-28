package items;

public class Magazine extends LibraryItem implements Borrowable {
    private String issue;

    public Magazine(String id, String title, String issue) {
        super(id, title);
        this.issue = issue;
    }

    @Override
    public String getType() { return "Magazine"; }

    @Override
    public int getFinePerDay() { return 1; }   // check the rate in your assignment spec
}