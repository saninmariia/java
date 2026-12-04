
import java.util.concurrent.atomic.AtomicInteger;

public class Account {

    private static final AtomicInteger NEXT_ID =
            new AtomicInteger(1);

    private final int id;
    private long balance;

    public Account(long balance) {

        if (balance < 0) {
            throw new IllegalArgumentException(
                    "Initial balance cannot be negative.");
        }

        this.id = NEXT_ID.getAndIncrement();
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public synchronized long getBalance() {
        return balance;
    }

    public synchronized boolean withdraw(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive.");
        }

        if (balance < amount) {
            return false;
        }

        balance -= amount;

        return true;
    }

    public synchronized void deposit(int amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be positive.");
        }

        balance += amount;
    }

    @Override
    public synchronized String toString() {

        return "Account " + id
                + ": " + balance;
    }
}
