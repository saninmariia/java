package lab10;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Zoo implements Serializable {

    private static final long serialVersionUID = 1L;

    private final List<Cage<?>> cages = new ArrayList<>();

    // Add a cage of any animal type
    public void addCage(Cage<?> cage) {
        cages.add(Objects.requireNonNull(cage));
    }

    // Return all cages
    public List<Cage<?>> getCages() {
        return List.copyOf(cages);
    }

    // Calculate the total number of animals
    public int getCountOfAnimals() {

        int total = 0;

        for (Cage<?> cage : cages) {
            total += cage.getOccupiedPlaces();
        }

        return total;
    }

    // Display zoo information
    public void displayZoo() {

        System.out.println("\n=== Zoo Information ===");

        for (Cage<?> cage : cages) {

            System.out.println("\n" + cage);

            for (Animal animal : cage.getAnimals()) {
                System.out.println("  - " + animal);
            }
        }

        System.out.println("\nTotal animals: "
                + getCountOfAnimals());
    }

    // Save zoo to a file
    public void saveToFile(String filename)
            throws IOException {

        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(filename))) {

            output.writeObject(this);
        }
    }

    // Load zoo from a file
    public static Zoo loadFromFile(String filename)
            throws IOException, ClassNotFoundException {

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(filename))) {

            Object data = input.readObject();

            if (!(data instanceof Zoo)) {
                throw new IOException("Invalid zoo file.");
            }

            return (Zoo) data;
        }
    }
}
