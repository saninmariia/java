import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class lab2 {

    public static void main(String[] args) {

        // Creating objects
        Student student1 = new Student("John", "Doe", 20);
        Student student2 = new Student("John", "Doe", 20);
        Student student3 = new Student("Alice", "Johnson", 19);

        compareStudents(student1, student2, student3);
        compareHashCodes(student1, student2, student3);
        testSerialization(student1);
    }

    // Object comparison
    public static void compareStudents(
            Student student1,
            Student student2,
            Student student3) {

        System.out.println("\n=== Object Comparison ===");

        System.out.println("Student 1 == Student 2: "
                + (student1 == student2));

        System.out.println("Student 1 equals Student 2: "
                + student1.equals(student2));

        System.out.println("Student 1 equals Student 3: "
                + student1.equals(student3));
    }

    // Hash code comparison
    public static void compareHashCodes(
            Student student1,
            Student student2,
            Student student3) {

        System.out.println("\n=== Hash Codes ===");

        int hash1 = student1.hashCode();
        int hash2 = student2.hashCode();
        int hash3 = student3.hashCode();

        System.out.println("Student 1: " + hash1);
        System.out.println("Student 2: " + hash2);
        System.out.println("Student 3: " + hash3);

        System.out.println("Hash code equality: "
                + (hash1 == hash2));
    }

    // Serialization and deserialization
    public static void testSerialization(Student student) {

        System.out.println("\n=== JSON Serialization ===");

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        String json = gson.toJson(student);

        System.out.println("Serialized JSON:");
        System.out.println(json);

        Student restoredStudent = gson.fromJson(
                json, Student.class);

        System.out.println("\nDeserialized Student:");
        System.out.println(restoredStudent);

        System.out.println("\nReference equality: "
                + (student == restoredStudent));

        System.out.println("Object equality: "
                + student.equals(restoredStudent));
    }
}
