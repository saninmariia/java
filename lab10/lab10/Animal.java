package lab10;
import java.io.Serializable;
import java.util.Objects;

// Base animal class
public abstract class Animal implements Serializable {

    private static final long serialVersionUID = 1L;

    private final String name;

    public Animal(String name) {
        this.name = Objects.requireNonNull(name);
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + ": " + name;
    }
}

// Mammals
abstract class Mammal extends Animal {

    public Mammal(String name) {
        super(name);
    }
}

// Birds
abstract class Bird extends Animal {

    public Bird(String name) {
        super(name);
    }
}

// Ungulates
abstract class Ungulate extends Mammal {

    public Ungulate(String name) {
        super(name);
    }
}

// Lion
class Lion extends Mammal {

    public Lion(String name) {
        super(name);
    }
}

// Eagle
class Eagle extends Bird {

    public Eagle(String name) {
        super(name);
    }
}

// Zebra
class Zebra extends Ungulate {

    public Zebra(String name) {
        super(name);
    }
}

// Giraffe
class Giraffe extends Ungulate {

    public Giraffe(String name) {
        super(name);
    }
}
