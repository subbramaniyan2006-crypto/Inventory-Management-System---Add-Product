import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;

public class Inventorymanagement{
    static ArrayList<String> productNames = new ArrayList<>();
    static ArrayList<Integer> productQuantities = new ArrayList<>();
    static ArrayList<Float> productPrices = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void addProduct() {
        System.out.print("Enter product name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter quantity: ");
        int quantity = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter price per unit: ");
        float price = Float.parseFloat(scanner.nextLine());

        for (int i = 0; i < productNames.size(); i++) {
            if (productNames.get(i).equalsIgnoreCase(name)) {
                productQuantities.set(i, productQuantities.get(i) + quantity);
                System.out.println("Product '" + name + "' updated successfully!\n");
                return;
            }
        }

        productNames.add(name);
        productQuantities.add(quantity);
        productPrices.add(price);
        System.out.println("Product '" + name + "' added successfully!\n");
    }

    public static void viewInventory() {
        
    }

    public static void updateProduct() {
        
    }

    public static void deleteProduct() {
        
    }

    public static void searchProduct() {
        
    }

    public static void saveInventory() throws Exception {
       
    }

    public static void main(String[] args) throws Exception {
        while (true) {
            System.out.println("1. Add Product");
            System.out.println("2. View Inventory");
            System.out.println("3. Update Stock");
            System.out.println("4. Delete Product");
            System.out.println("5. Search Product");
            System.out.println("6. Save & Exit");
            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                addProduct();
            } else if (choice.equals("2")) {
                viewInventory();
            } else if (choice.equals("3")) {
                updateProduct();
            } else if (choice.equals("4")) {
                deleteProduct();
            } else if (choice.equals("5")) {
                searchProduct();
            } else if (choice.equals("6")) {
                saveInventory();
                System.out.println("Exiting program...");
                break;
            } else {
                System.out.println("Invalid choice! Please try again.\n");
            }
        }
    }
}