import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// Bogie Class (Custom Object)
class Bogie {
    String name;
    int capacity;

    // Constructor
    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    // toString() for clean output
    @Override
    public String toString() {
        return name + " (Capacity: " + capacity + ")";
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Step 1: Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Step 2: Create List of Bogies
        List<Bogie> bogies = new ArrayList<>();

        // Step 3: Add Bogie Objects
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 78));
        bogies.add(new Bogie("First Class", 24));

        // Step 4: Display before sorting
        System.out.println("\nBogies before sorting:");
        for (Bogie b : bogies) {
            System.out.println(b);
        }

        // Step 5: Sort using Comparator (by capacity)
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        // Step 6: Display after sorting
        System.out.println("\nBogies sorted by capacity:");
        for (Bogie b : bogies) {
            System.out.println(b);
        }

        // Step 7: Program continues
        System.out.println("\nSystem ready for further operations.");
    }
}