// UC19: Binary Search for Bogie ID (Optimized Searching)

import java.util.Arrays;

public class TrainConsistManagementApp {

    // Binary Search method
    public static boolean binarySearch(String[] bogieIds, String key) {

        int low = 0;
        int high = bogieIds.length - 1;

        while (low <= high) {

            int mid = (low + high) / 2;

            int result = bogieIds[mid].compareTo(key);

            // Match found
            if (result == 0) {
                System.out.println("Bogie ID found at index: " + mid);
                return true;
            }

            // Search left half
            if (result > 0) {
                high = mid - 1;
            }
            // Search right half
            else {
                low = mid + 1;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        // Unsorted input (to demonstrate requirement handling)
        String[] bogieIds = {
                "BG309", "BG101", "BG550", "BG205", "BG412"
        };

        String searchKey = "BG205";

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(bogieIds));

        // Step 1: Sort before binary search (IMPORTANT)
        Arrays.sort(bogieIds);

        System.out.println("\nSorted Array:");
        System.out.println(Arrays.toString(bogieIds));

        System.out.println("\nSearching for: " + searchKey);

        // Step 2: Binary Search
        boolean found = binarySearch(bogieIds, searchKey);

        // Step 3: Result
        if (found) {
            System.out.println("Result: Bogie exists in the system.");
        } else {
            System.out.println("Result: Bogie NOT found.");
        }

        System.out.println("Program continues successfully...");
    }
}