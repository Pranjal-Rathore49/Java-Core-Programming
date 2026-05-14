class InvalidTransactionException extends Exception {
    public InvalidTransactionException(String message) {
        super(message);
    }
}

public class Transaction {
    public void process(int amount) throws InvalidTransactionException {
        if (amount < 0) throw new InvalidTransactionException("Negative Amount!");
    }
}