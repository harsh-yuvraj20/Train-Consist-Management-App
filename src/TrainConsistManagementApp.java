// UC17: Sorting Bogie Names Alphabetically using Arrays.sort()

import java.util.Arrays;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Array of bogie type names
        String[] bogieNames = {
                "Sleeper", "AC Chair", "First Class", "General", "Luxury"
        };

        // Before sorting
        System.out.println("Before Sorting:");
        System.out.println(Arrays.toString(bogieNames));

        // Sorting using built-in method
        Arrays.sort(bogieNames);

        // After sorting
        System.out.println("After Sorting:");
        System.out.println(Arrays.toString(bogieNames));

        System.out.println("Program continues successfully...");
    }
}