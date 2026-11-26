public class Main {
    public static void main(String[] args) {
        LibraryItem b = new Book("B1", "Clean Code", "Robert Martin");
        LibraryItem m = new Magazine("M1", "Wired", "Nov-2026");
        LibraryItem r = new ReferenceBook("R1", "Oxford Dictionary", "OUP");

        for (LibraryItem item : new LibraryItem[]{b, m, r}) {
            System.out.println(item.getId() + " " + item.getType() + " " + item.getStatus());
        }
    }
}