import java.util.Objects;
public final class Student {

    private final String name;
    private final String surname;
    private final int age;

    // Constructor
    public Student(String name, String surname, int age) {
        this.name = name;
        this.surname = surname;
        this.age = age;
    }

    // Object equality
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Student student = (Student) obj;

        return age == student.age
                && Objects.equals(name, student.name)
                && Objects.equals(surname, student.surname);
    }

    // Object hash code
    @Override
    public int hashCode() {
        return Objects.hash(name, surname, age);
    }

    // Object string representation
    @Override
    public String toString() {
        return "Student{name='" + name
                + "', surname='" + surname
                + "', age=" + age + "}";
    }
}
