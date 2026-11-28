package members;
import core.Loan;

import java.util.ArrayList;
import java.util.List;

public abstract class Member {
    private String id;
    private String name;
    private List<Loan> activeLoans;

    public Member(String id, String name) {
        this.id = id;
        this.name = name;
        this.activeLoans = new ArrayList<>();
    }

    public String getId() { return id; }

    public abstract int getMaxItems();     // each subclass sets its own limit
    public abstract int getLoanPeriod();   // each subclass sets its own days

    public boolean canBorrow() {
        return activeLoans.size() < getMaxItems();
    }

    public void addLoan(Loan loan) { activeLoans.add(loan); }

    public void removeLoan(Loan loan) { activeLoans.remove(loan); }

    public List<Loan> getActiveLoans() { return activeLoans; }
}