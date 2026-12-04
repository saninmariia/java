
import java.util.Objects;

public class RingBuffer<T> {

    private static class Node<T> {

        T value;
        Node<T> next;
    }

    private Node<T> head;
    private Node<T> tail;

    private final int capacity;

    private int headIndex = 0;
    private int tailIndex = 0;

    public RingBuffer(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be positive.");
        }

        this.capacity = capacity;

        Node<T> first = new Node<>();
        Node<T> current = first;

        // Create the remaining nodes,
        // including one reserved node
        for (int i = 0; i < capacity; i++) {

            current.next = new Node<>();
            current = current.next;
        }

        // Close the linked list into a ring
        current.next = first;

        head = first;
        tail = first;
    }

    public synchronized boolean isEmpty() {

        return head == tail;
    }

    public synchronized boolean isFull() {

        return tail.next == head;
    }

    public synchronized int size() {

        return (tailIndex - headIndex
                + capacity + 1) % (capacity + 1);
    }

    public int getCapacity() {

        return capacity;
    }

    // Add an element
    public synchronized void put(T value)
            throws InterruptedException {

        Objects.requireNonNull(value);

        while (isFull()) {

            wait();
        }

        tail.value = value;

        tail = tail.next;

        tailIndex =
                (tailIndex + 1) % (capacity + 1);

        notifyAll();
    }

    // Retrieve an element
    public synchronized T take()
            throws InterruptedException {

        while (isEmpty()) {

            wait();
        }

        T value = head.value;

        head.value = null;

        head = head.next;

        headIndex =
                (headIndex + 1) % (capacity + 1);

        notifyAll();

        return value;
    }
}
