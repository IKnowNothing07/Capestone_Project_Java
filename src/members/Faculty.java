package members;

public class Faculty extends Member {
    public Faculty(String id, String name) {
        super(id, name);
    }

    @Override
    public int getMaxItems() { return 7; }

    @Override
    public int getLoanPeriod() { return 30; }
}