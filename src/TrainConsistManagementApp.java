// UC20: Exception Handling During Search Operations

public class TrainConsistManagementApp {

    // Method to search bogie ID with validation
    public static boolean searchBogie(String[] bogies, String key) {

        // 🔴 Step 1: State validation (Fail-fast principle)
        if (bogies == null || bogies.length == 0) {
            throw new IllegalStateException("Search cannot be performed: No bogies available in the train.");
        }

        // 🔵 Step 2: Linear search after validation
        for (int i = 0; i < bogies.length; i++) {

            if (bogies[i].equals(key)) {
                System.out.println("Bogie found at index: " + i);
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {

        // Case 1: Empty bogie list (to show exception handling)
        String[] emptyBogies = {};

        // Case 2: Valid bogie list
        String[] bogies = {"BG101", "BG205", "BG309"};

        String searchKey = "BG205";

        System.out.println("=== UC20: Exception Handling During Search ===\n");

        // 🔴 Test 1: Empty array case (exception expected)
        try {
            System.out.println("Searching in empty train...");
            searchBogie(emptyBogies, searchKey);
        } catch (IllegalStateException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\n-----------------------------------\n");

        // 🟢 Test 2: Valid search case
        try {
            System.out.println("Searching in active train...");

            boolean result = searchBogie(bogies, searchKey);

            if (result) {
                System.out.println("Result: Bogie exists in train consist.");
            } else {
                System.out.println("Result: Bogie NOT found.");
            }

        } catch (IllegalStateException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        System.out.println("\nProgram continues safely...");
    }
}