
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Path;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class ZooTest {

    @TempDir
    Path tempDir;

    @Test
    void testLionCage() {

        LionCage cage = new LionCage(3);

        cage.addAnimal(new Lion("Simba"));
        cage.addAnimal(new Lion("Nala"));

        assertEquals(3, cage.getCapacity());
        assertEquals(2, cage.getOccupiedPlaces());
    }

    @Test
    void testBirdCage() {

        BirdCage cage = new BirdCage(2);

        cage.addAnimal(new Eagle("Storm"));

        assertEquals(1, cage.getOccupiedPlaces());
    }

    @Test
    void testUngulateCage() {

        UngulateCage cage = new UngulateCage(3);

        cage.addAnimal(new Zebra("Marty"));
        cage.addAnimal(new Giraffe("Melman"));

        assertEquals(2, cage.getOccupiedPlaces());
    }

    @Test
    void testRemoveAnimal() {

        LionCage cage = new LionCage(2);
        Lion lion = new Lion("Simba");

        cage.addAnimal(lion);
        cage.removeAnimal(lion);

        assertEquals(0, cage.getOccupiedPlaces());
    }

    @Test
    void testFullCageException() {

        LionCage cage = new LionCage(1);

        cage.addAnimal(new Lion("Simba"));

        assertThrows(
                IllegalStateException.class,
                () -> cage.addAnimal(new Lion("Nala"))
        );

        assertEquals(1, cage.getOccupiedPlaces());
    }

    @Test
    void testMissingAnimalException() {

        LionCage cage = new LionCage(2);

        assertThrows(
                NoSuchElementException.class,
                () -> cage.removeAnimal(new Lion("Simba"))
        );
    }

    @Test
    void testZooAnimalCount() {

        Zoo zoo = new Zoo();

        LionCage lions = new LionCage(3);
        BirdCage birds = new BirdCage(3);
        UngulateCage ungulates = new UngulateCage(3);

        lions.addAnimal(new Lion("Simba"));
        birds.addAnimal(new Eagle("Storm"));
        ungulates.addAnimal(new Zebra("Marty"));
        ungulates.addAnimal(new Giraffe("Melman"));

        zoo.addCage(lions);
        zoo.addCage(birds);
        zoo.addCage(ungulates);

        assertEquals(4, zoo.getCountOfAnimals());
    }

    @Test
    void testInvalidCapacity() {

        assertThrows(
                IllegalArgumentException.class,
                () -> new LionCage(0)
        );
    }

    @Test
    void testSerialization() throws Exception {

        Zoo zoo = new Zoo();

        LionCage cage = new LionCage(3);
        cage.addAnimal(new Lion("Simba"));

        zoo.addCage(cage);

        String filename = tempDir
                .resolve("test-zoo.dat")
                .toString();

        zoo.saveToFile(filename);

        Zoo restoredZoo = Zoo.loadFromFile(filename);

        assertNotSame(zoo, restoredZoo);
        assertEquals(1, restoredZoo.getCountOfAnimals());

        Cage<?> restoredCage =
                restoredZoo.getCages().get(0);

        assertInstanceOf(LionCage.class, restoredCage);
        assertEquals(3, restoredCage.getCapacity());

        Animal restoredAnimal =
                restoredCage.getAnimals().get(0);

        assertInstanceOf(Lion.class, restoredAnimal);
        assertEquals("Simba", restoredAnimal.getName());
    }
}
