import java.util.Scanner;

/**
 * 3. Testing program for the Product class.
 */
public class Main {
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Product product = new Product(); // starts with default values

        System.out.println("===== ENTER PRODUCT INFORMATION =====");

        // Each value goes through the setter, which validates it.
        // If the setter rejects a value, the user is asked again.
        while (true) {
            try {
                product.setId(readInt("Enter ID: "));
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }

        while (true) {
            try {
                product.setName(readLine("Enter product name: "));
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }

        product.setThumbnail(readLine("Enter thumbnail path: "));

        while (true) {
            try {
                product.setPrice(readDouble("Enter price: "));
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }

        while (true) {
            try {
                product.setQty(readInt("Enter quantity in stock: "));
                break;
            } catch (IllegalArgumentException e) {
                System.out.println("  Error: " + e.getMessage());
            }
        }

        product.setDescription(readLine("Enter description: "));

        System.out.println();
        product.displayInfo();

        // Order
        System.out.println();
        int orderQty = readInt("Enter desired order quantity: ");

        if (orderQty <= 0) {
            System.out.println("Order quantity must be greater than 0.");
        } else if (product.checkAvailability(orderQty)) {
            double total = product.placeOrder(orderQty);
            System.out.println("Order placed successfully!");
            System.out.println("Ordered quantity : " + orderQty);
            System.out.println("Total price      : " + String.format("%,.2f", total));
            System.out.println("Remaining stock  : " + product.getQty());
        } else {
            System.out.println("Not enough quantity in stock. Available: " + product.getQty());
        }

        System.out.println();
        product.displayInfo();
        sc.close();
    }

    // ---------- Input helpers (re-ask until the input is valid) ----------
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("  Error: please enter a whole number.");
            }
        }
    }

    private static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("  Error: please enter a number.");
            }
        }
    }
}
