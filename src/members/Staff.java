package members;

public class Staff extends Member {
    public Staff(String id, String name) {
        super(id, name);
    }

    @Override
    public int getMaxItems() { return 5; }

    @Override
    public int getLoanPeriod() { return 21; }
}