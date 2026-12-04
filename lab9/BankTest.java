
import java.util.Random;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

public class BankTest {

    private static final int ACCOUNT_COUNT = 100;
    private static final int THREAD_COUNT = 5_000;

    private static long calculateTotal(Account[] accounts) {

        long total = 0;

        for (Account account : accounts) {
            total += account.getBalance();
        }

        return total;
    }

    private static boolean checkBalances(Account[] accounts) {

        for (Account account : accounts) {

            if (account.getBalance() < 0) {
                return false;
            }
        }

        return true;
    }

    public static void run() throws InterruptedException {

        System.out.println("\n=== TASK 9.1: BANK ===");

        Bank bank = new Bank();

        Random random = new Random();

        Account[] accounts =
                new Account[ACCOUNT_COUNT];

        // Generate accounts with random balances
        for (int i = 0; i < accounts.length; i++) {

            long balance =
                    1_000 + random.nextInt(9_001);

            accounts[i] = new Account(balance);
        }

        long initialTotal =
                calculateTotal(accounts);

        System.out.println("Accounts: " + ACCOUNT_COUNT);

        System.out.println("Virtual threads: "
                + THREAD_COUNT);

        System.out.println("Initial total: "
                + initialTotal);

        AtomicInteger successful =
                new AtomicInteger();

        AtomicInteger rejected =
                new AtomicInteger();

        AtomicInteger errors =
                new AtomicInteger();

        CountDownLatch ready =
                new CountDownLatch(THREAD_COUNT);

        CountDownLatch start =
                new CountDownLatch(1);

        CountDownLatch finish =
                new CountDownLatch(THREAD_COUNT);

        Thread[] threads =
                new Thread[THREAD_COUNT];

        // Create transfer threads
        for (int i = 0; i < THREAD_COUNT; i++) {

            threads[i] = Thread.ofVirtual()
                    .unstarted(() -> {

                ready.countDown();

                try {

                    start.await();

                    ThreadLocalRandom threadRandom =
                            ThreadLocalRandom.current();

                    int fromIndex =
                            threadRandom.nextInt(
                                    ACCOUNT_COUNT);

                    int toIndex;

                    do {

                        toIndex =
                                threadRandom.nextInt(
                                        ACCOUNT_COUNT);

                    } while (fromIndex == toIndex);

                    int amount =
                            threadRandom.nextInt(1, 1_001);

                    boolean result = bank.transfer(
                            accounts[fromIndex],
                            accounts[toIndex],
                            amount);

                    if (result) {
                        successful.incrementAndGet();
                    } else {
                        rejected.incrementAndGet();
                    }

                } catch (InterruptedException e) {

                    errors.incrementAndGet();
                    Thread.currentThread().interrupt();

                } catch (RuntimeException e) {

                    errors.incrementAndGet();

                } finally {

                    finish.countDown();
                }
            });

            threads[i].start();
        }

        // Wait until all threads are ready
        ready.await();

        long startTime = System.nanoTime();

        // Release all transfer threads
        start.countDown();

        // Wait for all transfers to finish
        finish.await();

        for (Thread thread : threads) {
            thread.join();
        }

        long elapsedTime =
                System.nanoTime() - startTime;

        long finalTotal =
                calculateTotal(accounts);

        boolean totalsEqual =
                initialTotal == finalTotal;

        boolean validBalances =
                checkBalances(accounts);

        int completed =
                successful.get() + rejected.get();

        System.out.println("\n=== BANK RESULTS ===");

        System.out.println("Successful transfers: "
                + successful.get());

        System.out.println("Rejected transfers: "
                + rejected.get());

        System.out.println("Errors: "
                + errors.get());

        System.out.println("Completed transfers: "
                + completed);

        System.out.println("Final total: "
                + finalTotal);

        System.out.println("Difference: "
                + (finalTotal - initialTotal));

        System.out.println("Totals are equal: "
                + totalsEqual);

        System.out.println("All balances are non-negative: "
                + validBalances);

        System.out.printf("Execution time: %.3f ms%n",
                elapsedTime / 1_000_000.0);

        boolean passed =
                totalsEqual
                && validBalances
                && completed == THREAD_COUNT
                && errors.get() == 0;

        System.out.println("Bank test passed: "
                + passed);
    }
}
