package lab10;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;

// Generic cage
public abstract class Cage<T extends Animal>
        implements Serializable {

    private static final long serialVersionUID = 1L;

    private final int capacity;
    private final List<T> animals;

    public Cage(int capacity) {

        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Capacity must be positive.");
        }

        this.capacity = capacity;
        this.animals = new ArrayList<>();
    }

    // Maximum capacity
    public int getCapacity() {
        return capacity;
    }

    // Occupied places
    public int getOccupiedPlaces() {
        return animals.size();
    }

    // Add animal
    public void addAnimal(T animal) {

        Objects.requireNonNull(animal);

        if (animals.size() >= capacity) {
            throw new IllegalStateException(
                    "The cage is full.");
        }

        animals.add(animal);
    }

    // Remove animal
    public void removeAnimal(T animal) {

        if (!animals.remove(animal)) {
            throw new NoSuchElementException(
                    "The animal is not in the cage.");
        }
    }

    // Return a protected list of animals
    public List<T> getAnimals() {
        return List.copyOf(animals);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName()
                + " [" + getOccupiedPlaces()
                + "/" + capacity + "]";
    }
}

// Cage for mammals
abstract class MammalCage<T extends Mammal>
        extends Cage<T> {

    public MammalCage(int capacity) {
        super(capacity);
    }
}

// Cage for lions
class LionCage extends MammalCage<Lion> {

    public LionCage(int capacity) {
        super(capacity);
    }
}

// Cage for ungulates
class UngulateCage extends MammalCage<Ungulate> {

    public UngulateCage(int capacity) {
        super(capacity);
    }
}

// Cage for birds
class BirdCage extends Cage<Bird> {

    public BirdCage(int capacity) {
        super(capacity);
    }
}
