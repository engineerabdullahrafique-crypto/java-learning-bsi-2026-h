package main;

import controller.AccessoriesController;
import controller.LaptopController;
import controller.PhoneController;

import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static LaptopController laptopController = new LaptopController();
    private static PhoneController phoneController = new PhoneController();
    private static AccessoriesController accessoriesController = new AccessoriesController();

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== ELECTRONICS WAREHOUSE SYSTEM =====");
            System.out.println("1. Load Products from CSV");
            System.out.println("2. Laptop Operations");
            System.out.println("3. Phone Operations");
            System.out.println("4. Accessories Operations");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    loadCSV();
                    break;
                case 2:
                    laptopMenu();
                    break;
                case 3:
                    phoneMenu();
                    break;
                case 4:
                    accessoriesMenu();
                    break;
                case 5:
                    System.out.println("Exiting system...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void laptopMenu() {
        while (true) {
            System.out.println("\n--- Laptop Menu ---");
            System.out.println("1. Add Laptop");
            System.out.println("2. Update Laptop");
            System.out.println("3. Delete Laptop");
            System.out.println("4. Search Laptop by ID");
            System.out.println("5. Back");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    laptopController.addLaptop();
                    break;
                case 2:
                    laptopController.updateLaptop();
                    break;
                case 3:
                     laptopController.deleteLaptop();
                    break;
                case 4:
                     laptopController.searchById();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void phoneMenu() {
        while (true) {
            System.out.println("\n--- Phone Menu ---");
            System.out.println("1. Add Phone");
            System.out.println("2. Update Phone");
            System.out.println("3. Delete Phone");
            System.out.println("4. Search Phone by ID");
            System.out.println("5. Back");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    phoneController.add();
                    break;
                case 2:
                    phoneController.updateLaptop(); // rename later
                    break;
                case 3:
                    // phoneController.delete();
                    break;
                case 4:
                    // phoneController.searchById();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void accessoriesMenu() {
        while (true) {
            System.out.println("\n--- Accessories Menu ---");
            System.out.println("1. Add Accessory");
            System.out.println("2. Update Accessory");
            System.out.println("3. Delete Accessory");
            System.out.println("4. Search Accessory by ID");
            System.out.println("5. Back");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    accessoriesController.addLaptop(); // rename later
                    break;
                case 2:
                    accessoriesController.updateLaptop(); // rename later
                    break;
                case 3:
                    // accessoriesController.delete();
                    break;
                case 4:
                    // accessoriesController.searchById();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void loadCSV() {
        System.out.println("CSV Loading feature coming soon...");
    }
}