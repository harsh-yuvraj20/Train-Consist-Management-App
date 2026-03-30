import java.util.ArrayList;
import java.util.List;

// Bogie Class
class Bogie {
    String name;
    int capacity;

    // Constructor
    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    // toString()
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

        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 78));
        bogies.add(new Bogie("First Class", 24));

        // Step 3: Display Bogies
        System.out.println("\nBogie List:");
        for (Bogie b : bogies) {
            System.out.println(b);
        }

        // Step 4: Calculate Total Capacity using Stream
        int totalCapacity = bogies.stream()
                .map(b -> b.capacity)           // extract capacity
                .reduce(0, Integer::sum);       // sum all values

        // Step 5: Display Total Capacity
        System.out.println("\nTotal Seating Capacity: " + totalCapacity);

        // Step 6: Program continues
        System.out.println("\nSystem ready for further operations.");
    }
}