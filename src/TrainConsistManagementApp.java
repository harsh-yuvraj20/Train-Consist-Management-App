import java.util.ArrayList;
import java.util.List;

// Goods Bogie Class
class GoodsBogie {
    String type;   // Rectangular / Cylindrical
    String cargo;  // Coal / Petroleum etc.

    // Constructor
    GoodsBogie(String type, String cargo) {
        this.type = type;
        this.cargo = cargo;
    }

    // toString()
    @Override
    public String toString() {
        return type + " Bogie carrying " + cargo;
    }
}

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        // Step 1: Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Step 2: Create list of goods bogies
        List<GoodsBogie> goodsBogies = new ArrayList<>();

        goodsBogies.add(new GoodsBogie("Rectangular", "Coal"));
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum"));
        goodsBogies.add(new GoodsBogie("Rectangular", "Steel"));
        goodsBogies.add(new GoodsBogie("Cylindrical", "Petroleum")); // valid

        // Step 3: Display Bogies
        System.out.println("\nGoods Bogies:");
        for (GoodsBogie b : goodsBogies) {
            System.out.println(b);
        }

        // Step 4: Safety Compliance Check using Stream
        boolean isSafe = goodsBogies.stream()
                .allMatch(b -> {
                    if (b.type.equals("Cylindrical")) {
                        return b.cargo.equals("Petroleum");
                    }
                    return true; // other bogies are allowed
                });

        // Step 5: Display Result
        System.out.println("\nSafety Compliance Check:");

        if (isSafe) {
            System.out.println("Train is SAFE for operation");
        } else {
            System.out.println("Train is NOT SAFE (Invalid cargo detected)");
        }

        // Step 6: Program continues
        System.out.println("\nSystem ready for further operations.");
    }
}