package app;
import core.*;
import items.*;
import exceptions.*;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Library library = new Library();
        Scanner in = new Scanner(System.in);

        while (in.hasNextLine()) {
            String line = in.nextLine().trim();
            if (line.isEmpty()) continue;

            try {
                processCommand(line, library);
            } catch (Exception e) {                       // the single catch point
                System.out.println("ERROR " + e.getMessage());
            }
        }
    }

    private static void processCommand(String line, Library library) throws Exception {
        String[] p = line.split("\\|");

        switch (p[0]) {
            case "ADD_BOOK":
                library.addBook(p[1], p[2], p[3]);
                System.out.println("OK");
                break;

            case "ADD_MAGAZINE":
                library.addMagazine(p[1], p[2], p[3]);
                System.out.println("OK");
                break;

            case "ADD_REFERENCE":
                library.addReferenceBook(p[1], p[2], p[3]);
                System.out.println("OK");
                break;

            case "ADD_MEMBER":
                library.addMember(p[1], p[2], p[3]);
                System.out.println("OK");
                break;

            case "BORROW": {
                Loan loan = library.borrowItem(p[1], p[2]);
                System.out.println("OK due on day " + loan.getDueDay());
                break;
            }

            case "RETURN": {
                int fine = library.returnItem(p[1]);
                System.out.println("OK fine " + fine);
                break;
            }

            case "ADVANCE":
                library.advanceDays(Integer.parseInt(p[1]));
                System.out.println("OK today is day " + library.getCurrentDay());
                break;

            case "SEARCH": {
                List<LibraryItem> found = library.searchItems(p[1]);
                if (found.isEmpty()) {
                    System.out.println("NONE");
                } else {
                    for (LibraryItem item : found) {
                        System.out.println(item.getId() + "|" + item.getType() + "|" + item.getTitle());
                    }
                }
                break;
            }

            case "LOANS": {
                List<Loan> loans = library.getMemberLoans(p[1]);
                if (loans.isEmpty()) {
                    System.out.println("NONE");
                } else {
                    for (Loan l : loans) {
                        System.out.println(l.getItem().getId() + "|" + l.getItem().getTitle()
                                + "|" + l.getDueDay());
                    }
                }
                break;
            }

            case "OVERDUE": {
                int today = library.getCurrentDay();
                List<Loan> overdue = library.getOverdueLoans();
                if (overdue.isEmpty()) {
                    System.out.println("NONE");
                } else {
                    for (Loan l : overdue) {
                        System.out.println(l.getItem().getId() + "|" + l.getMember().getId()
                                + "|" + l.getDaysLate(today) + "|" + l.calculateFine(today));
                    }
                }
                break;
            }

            case "INVENTORY": {
                List<LibraryItem> all = library.getInventory();
                if (all.isEmpty()) {
                    System.out.println("NONE");
                } else {
                    for (LibraryItem item : all) {
                        System.out.println(item.getId() + "|" + item.getType() + "|" + item.getStatus());
                    }
                }
                break;
            }

            default:
                throw new InvalidInputException("unknown command " + p[0]);
        }
    }
}