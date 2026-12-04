
import java.util.concurrent.atomic.AtomicInteger;

public class Producer implements Runnable {

    private final int id;

    private final RingBuffer<String> buffer;

    private final AtomicInteger messageCounter;

    public Producer(
            int id,
            RingBuffer<String> buffer,
            AtomicInteger messageCounter) {

        this.id = id;
        this.buffer = buffer;
        this.messageCounter = messageCounter;
    }

    @Override
    public void run() {

        try {

            while (!Thread.currentThread().isInterrupted()) {

                int messageId =
                        messageCounter.incrementAndGet();

                String message =
                        "Потік № " + id
                        + " згенерував повідомлення "
                        + messageId;

                buffer.put(message);
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }
}
