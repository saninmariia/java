
import java.util.Objects;

public class Bank {

    public boolean transfer(
            Account from,
            Account to,
            int amount) {

        Objects.requireNonNull(from);
        Objects.requireNonNull(to);

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Transfer amount must be positive.");
        }

        if (from == to) {
            return false;
        }

        // Define a consistent locking order
        Account first;
        Account second;

        if (from.getId() < to.getId()) {

            first = from;
            second = to;

        } else {

            first = to;
            second = from;
        }

        // Lock both accounts
        synchronized (first) {

            synchronized (second) {

                // Check available funds
                if (from.getBalance() < amount) {
                    return false;
                }

                // Execute the transfer
                from.withdraw(amount);
                to.deposit(amount);

                return true;
            }
        }
    }
}
