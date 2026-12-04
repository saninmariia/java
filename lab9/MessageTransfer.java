
public class MessageTransfer implements Runnable {

    private final int id;

    private final RingBuffer<String> source;

    private final RingBuffer<String> destination;

    public MessageTransfer(
            int id,
            RingBuffer<String> source,
            RingBuffer<String> destination) {

        this.id = id;
        this.source = source;
        this.destination = destination;
    }

    @Override
    public void run() {

        try {

            while (!Thread.currentThread().isInterrupted()) {

                String originalMessage =
                        source.take();

                String transferredMessage =
                        "Потік № " + id
                        + " переклав повідомлення "
                        + "[" + originalMessage + "]";

                destination.put(
                        transferredMessage);
            }

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();
        }
    }
}
