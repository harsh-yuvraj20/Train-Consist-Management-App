import java.util.LinkedHashSet;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Step 1: Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Step 2: Initialize LinkedHashSet for train formation
        LinkedHashSet<String> trainFormation = new LinkedHashSet<>();

        // Step 3: Add bogies (insertion order maintained)
        System.out.println("\nAdding bogies to train...");

        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // Step 4: Attempt to add duplicate
        System.out.println("\nAttempting to add duplicate bogie: Sleeper");
        trainFormation.add("Sleeper"); // duplicate (ignored automatically)

        // Step 5: Display final formation
        System.out.println("\nFinal Train Formation (Insertion Order Preserved, No Duplicates):");
        System.out.println(trainFormation);

        // Step 6: Program continues
        System.out.println("\nSystem ready for further operations.");
    }
}