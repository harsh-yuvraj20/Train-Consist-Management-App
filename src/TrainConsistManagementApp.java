// UC18: Linear Search for Bogie ID (Array-Based Searching)

public class TrainConsistManagementApp {

    // Method to perform Linear Search
    public static boolean linearSearch(String[] bogieIds, String searchKey) {

        // Traverse array sequentially
        for (int i = 0; i < bogieIds.length; i++) {

            // Compare using equals()
            if (bogieIds[i].equals(searchKey)) {
                System.out.println("Bogie ID found at position: " + i);
                return true; // Early termination
            }
        }

        // If not found
        return false;
    }

    public static void main(String[] args) {

        // Array of bogie IDs (unsorted)
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        // Search key (you can change this for testing)
        String searchKey = "BG309";

        System.out.println("Searching for Bogie ID: " + searchKey);

        // Perform search
        boolean found = linearSearch(bogieIds, searchKey);

        // Display result
        if (found) {
            System.out.println("Result: Bogie exists in the train consist.");
        } else {
            System.out.println("Result: Bogie NOT found.");
        }

        System.out.println("Program continues successfully...");
    }
}