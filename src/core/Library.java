package core;
import items.*;
import members.*;
import exceptions.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class Library {
    private Map<String, LibraryItem> items = new LinkedHashMap<>();
    private Map<String, Member> members = new LinkedHashMap<>();
    private List<Loan> activeLoans = new ArrayList<>();
    private int currentDay = 0;

    // ---------- adding items ----------
    public void addBook(String id, String title, String author) throws InvalidInputException {
        checkNewItem(id, title);
        items.put(id, new Book(id, title, author));
    }

    public void addMagazine(String id, String title, String issue) throws InvalidInputException {
        checkNewItem(id, title);
        items.put(id, new Magazine(id, title, issue));
    }

    public void addReferenceBook(String id, String title, String author) throws InvalidInputException {
        checkNewItem(id, title);
        items.put(id, new ReferenceBook(id, title, author));
    }

    private void checkNewItem(String id, String title) throws InvalidInputException {
        if (id == null || id.isBlank() || title == null || title.isBlank())
            throw new InvalidInputException("Item id and title must not be empty");
        if (items.containsKey(id))
            throw new InvalidInputException("Item id already exists: " + id);
    }

    // ---------- adding members ----------
    public void addMember(String id, String name, String type) throws InvalidInputException {
        if (id == null || id.isBlank() || name == null || name.isBlank())
            throw new InvalidInputException("Member id and name must not be empty");
        if (members.containsKey(id))
            throw new InvalidInputException("Member id already exists: " + id);

        switch (type.toLowerCase()) {
            case "student": members.put(id, new Student(id, name)); break;
            case "staff":   members.put(id, new Staff(id, name));   break;
            case "faculty": members.put(id, new Faculty(id, name)); break;
            default: throw new InvalidInputException("Unknown member type: " + type);
        }
    }

    // ---------- borrow / return ----------
    public Loan borrowItem(String memberId, String itemId)
            throws MemberNotFoundException, ItemNotFoundException,
                   ItemNotAvailableException, BorrowLimitExceededException {
        Member member = members.get(memberId);
        if (member == null) throw new MemberNotFoundException("member " + memberId + " not found");

        LibraryItem item = items.get(itemId);
        if (item == null) throw new ItemNotFoundException("item " + itemId + " not found");

        if (!item.isBorrowable())
            throw new ItemNotAvailableException(itemId + " cannot be borrowed");
        if (item.isOnLoan())
            throw new ItemNotAvailableException(itemId + " is on loan");
        if (!member.canBorrow())
            throw new BorrowLimitExceededException(memberId + " has reached the limit of " + member.getMaxItems());

        Loan loan = new Loan(item, member, currentDay);
        item.setCurrentLoan(loan);
        member.addLoan(loan);
        activeLoans.add(loan);
        return loan;
    }

    public int returnItem(String itemId) throws ItemNotFoundException, ItemNotOnLoanException {
        LibraryItem item = items.get(itemId);
        if (item == null) throw new ItemNotFoundException("item " + itemId + " not found");
        if (!item.isOnLoan()) throw new ItemNotOnLoanException(itemId + " is not on loan");

        Loan loan = null;
        for (Loan l : activeLoans) {
            if (l.getItem() == item) { loan = l; break; }
        }

        int fine = loan.calculateFine(currentDay);
        loan.getMember().removeLoan(loan);
        activeLoans.remove(loan);
        item.setCurrentLoan(null);
        return fine;
    }

    // ---------- time ----------
    public void advanceDays(int days) throws InvalidInputException {
        if (days < 0) throw new InvalidInputException("Days must not be negative");
        currentDay += days;
    }

    // ---------- queries ----------
    public List<LibraryItem> searchItems(String text) {
        List<LibraryItem> result = new ArrayList<>();
        String q = text.toLowerCase();
        for (LibraryItem item : items.values()) {
            if (item.getTitle().toLowerCase().contains(q)) result.add(item);
        }
        result.sort(Comparator.comparing(LibraryItem::getTitle, String.CASE_INSENSITIVE_ORDER)
                .thenComparing(LibraryItem::getId));
        return result;
    }

    public List<Loan> getMemberLoans(String memberId) throws MemberNotFoundException {
        Member member = members.get(memberId);
        if (member == null) throw new MemberNotFoundException("member " + memberId + " not found");
        List<Loan> result = new ArrayList<>(member.getActiveLoans());
        result.sort(Comparator.comparingInt(Loan::getDueDay)
                .thenComparing(l -> l.getItem().getId()));
        return result;
    }

    public List<Loan> getOverdueLoans() {
        List<Loan> result = new ArrayList<>();
        for (Loan l : activeLoans) {
            if (l.isOverdue(currentDay)) result.add(l);
        }
        result.sort(Comparator.comparingInt((Loan l) -> l.getDaysLate(currentDay)).reversed()
                .thenComparing(l -> l.getItem().getId()));
        return result;
    }

    public List<LibraryItem> getInventory() {
        List<LibraryItem> result = new ArrayList<>(items.values());
        result.sort(Comparator.comparing(LibraryItem::getId));
        return result;
    }

    public int getCurrentDay() { return currentDay; }
}