package core;
import items.*;
import members.*;
import exceptions.*;

public class Loan {
    private LibraryItem item;
    private Member member;
    private int borrowDay;
    private int dueDay;

    public Loan(LibraryItem item, Member member, int borrowDay) {
        this.item = item;
        this.member = member;
        this.borrowDay = borrowDay;
        this.dueDay = borrowDay + member.getLoanPeriod();
    }

    public LibraryItem getItem() { return item; }
    public Member getMember() { return member; }
    public int getDueDay() { return dueDay; }

    public boolean isOverdue(int currentDay) {
        return currentDay > dueDay;
    }

    public int getDaysLate(int currentDay) {
        return isOverdue(currentDay) ? currentDay - dueDay : 0;
    }

    public int calculateFine(int currentDay) {
        int daysLate = getDaysLate(currentDay);
        if (daysLate == 0) return 0;
        return daysLate * ((Borrowable) item).getFinePerDay();
    }
}