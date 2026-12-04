
import java.util.HashSet;
import java.util.Set;

import java.util.concurrent.atomic.AtomicInteger;

public class ProducerConsumer {

    private static final int BUFFER_CAPACITY = 20;

    private static final int PRODUCER_COUNT = 5;

    private static final int TRANSFER_COUNT = 2;

    private static final int MESSAGE_COUNT = 100;

    public static void run()
            throws InterruptedException {

        System.out.println(
                "\n=== TASK 9.2: PRODUCER-CONSUMER ===");

        RingBuffer<String> firstBuffer =
                new RingBuffer<>(BUFFER_CAPACITY);

        RingBuffer<String> secondBuffer =
                new RingBuffer<>(BUFFER_CAPACITY);

        AtomicInteger messageCounter =
                new AtomicInteger();

        Thread[] workers =
                new Thread[
                        PRODUCER_COUNT + TRANSFER_COUNT];

        // Create producer threads
        for (int i = 0; i < PRODUCER_COUNT; i++) {

            Thread producer = new Thread(
                    new Producer(
                            i + 1,
                            firstBuffer,
                            messageCounter),
                    "Producer-" + (i + 1));

            producer.setDaemon(true);

            workers[i] = producer;
        }

        // Create transfer threads
        for (int i = 0; i < TRANSFER_COUNT; i++) {

            int id = PRODUCER_COUNT + i + 1;

            Thread transfer = new Thread(
                    new MessageTransfer(
                            id,
                            firstBuffer,
                            secondBuffer),
                    "Transfer-" + id);

            transfer.setDaemon(true);

            workers[PRODUCER_COUNT + i] =
                    transfer;
        }

        System.out.println("Producers: "
                + PRODUCER_COUNT);

        System.out.println("Transfer threads: "
                + TRANSFER_COUNT);

        System.out.println("Buffer capacity: "
                + BUFFER_CAPACITY);

        boolean allDaemon = true;

        for (Thread worker : workers) {

            if (!worker.isDaemon()) {
                allDaemon = false;
            }
        }

        System.out.println("All workers are daemon: "
                + allDaemon);

        Set<String> uniqueMessages =
                new HashSet<>();

        int received = 0;

        long startTime = System.nanoTime();

        try {

            // Start all worker threads
            for (Thread worker : workers) {

                worker.start();
            }

            System.out.println("\n=== MESSAGES ===");

            // Read exactly 100 messages
            for (int i = 0; i < MESSAGE_COUNT; i++) {

                String message =
                        secondBuffer.take();

                received++;

                uniqueMessages.add(message);

                System.out.printf(
                        "%03d. %s%n",
                        received,
                        message);
            }

        } finally {

            // Stop workers after receiving messages
            for (Thread worker : workers) {

                worker.interrupt();
            }

            for (Thread worker : workers) {

                worker.join();
            }
        }

        long elapsedTime =
                System.nanoTime() - startTime;

        System.out.println(
                "\n=== PRODUCER-CONSUMER RESULTS ===");

        System.out.println("Messages received: "
                + received);

        System.out.println("Unique received messages: "
                + uniqueMessages.size());

        System.out.println("Message IDs allocated: "
                + messageCounter.get());

        System.out.println("First buffer remaining: "
                + firstBuffer.size());

        System.out.println("Second buffer remaining: "
                + secondBuffer.size());

        System.out.println("All workers are daemon: "
                + allDaemon);

        System.out.printf("Execution time: %.3f ms%n",
                elapsedTime / 1_000_000.0);

        boolean passed =
                received == MESSAGE_COUNT
                && uniqueMessages.size() == MESSAGE_COUNT
                && allDaemon;

        System.out.println(
                "Producer-consumer test passed: "
                + passed);
    }
}
