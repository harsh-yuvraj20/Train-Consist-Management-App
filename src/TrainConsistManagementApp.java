import java.util.HashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Step 1: Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Step 2: Initialize HashSet for Bogie IDs
        Set<String> bogieIds = new HashSet<>();

        // Step 3: Add Bogie IDs (including duplicates)
        System.out.println("\nAdding bogie IDs...");

        bogieIds.add("BG101");
        bogieIds.add("BG102");
        bogieIds.add("BG103");
        bogieIds.add("BG101"); // duplicate
        bogieIds.add("BG102"); // duplicate

        // Step 4: Display Unique Bogie IDs
        System.out.println("\nUnique Bogie IDs (duplicates removed automatically):");
        System.out.println(bogieIds);

        // Step 5: Program Continues
        System.out.println("\nSystem ready for further operations.");
    }
}