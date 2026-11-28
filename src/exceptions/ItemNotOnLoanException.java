package exceptions;

public class ItemNotOnLoanException extends Exception {
    public ItemNotOnLoanException(String message) { super(message); }
}