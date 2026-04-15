import controller.AccessoriesController;
import controller.LaptopController;
import controller.PhoneController;
import controller.UserController;
import dto.UserDto;
import enums.Role;
import service.CsvService;

import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);

    private static LaptopController laptopController = new LaptopController();
    private static PhoneController phoneController = new PhoneController();
    private static AccessoriesController accessoriesController = new AccessoriesController();
    private static CsvService csvService = new CsvService();
    private static UserController userController = new UserController();
    private static UserDto loggedInUser = null;

    public static void main(String[] args) {

        while (true) {
            if (loggedInUser == null) {
                authMenu();
            } else {
                mainMenu();
            }
        }
    }

    private static void authMenu() {
        System.out.println("\n===== AUTH SYSTEM =====");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("3. Exit");
        System.out.print("Enter choice: ");

        int choice = Integer.parseInt(scanner.nextLine());

        switch (choice) {
            case 1:
                loggedInUser = userController.login();
                break;
            case 2:
                userController.register();
                break;
            case 3:
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private static void mainMenu() {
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
                    if (loggedInUser != null && loggedInUser.getRole() == Role.ADMIN) {
                        loadCSV();
                    } else {
                        System.out.println("Access denied! ADMIN only.");
                    }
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
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void loadCSV() {
        System.out.println("\n--- CSV Loader ---");

        System.out.print("Enter CSV file name (inside resources): ");
        String fileName = scanner.nextLine();

        if (fileName.isBlank()) {
            fileName = "product.csv";
        }

        csvService.loadCsvFromResources(fileName);

        System.out.println("CSV loading started...");
    }

    private static void laptopMenu() {
        while (true) {
            System.out.println("\n--- Laptop Menu ---");
            System.out.println("1. Add Laptop");
            System.out.println("2. Update Laptop");
            System.out.println("3. Delete Laptop");
            System.out.println("4. Search Laptop by ID");
            System.out.println("5. Search Laptop by Name");
            System.out.println("6. Back");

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
                    laptopController.searchLaptopById();
                    break;
                case 5:
                    laptopController.searchLaptopByName();
                    break;
                case 6:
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
            System.out.println("5. Search Phone by Name");
            System.out.println("6. Back");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    phoneController.addPhone();
                    break;
                case 2:
                    phoneController.updatePhone();
                    break;
                case 3:
                    phoneController.deletePhone();
                    break;
                case 4:
                    phoneController.searchPhoneById();
                    break;
                case 5:
                    phoneController.searchPhoneByName();
                    break;
                case 6:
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
            System.out.println("5. Search Accessory by Name");
            System.out.println("6. Back");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    accessoriesController.addAccessory();
                    break;
                case 2:
                    accessoriesController.updateAccessory();
                    break;
                case 3:
                    accessoriesController.deleteAccessory();
                    break;
                case 4:
                    accessoriesController.searchAccessoryById();
                    break;
                case 5:
                    accessoriesController.searchAccessoryByName();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}