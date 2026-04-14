package inputvalidation;

import java.util.Scanner;

public class NumberInputValidation {
    private static final Scanner scanner = new Scanner(System.in);

    public static int getValidInt(String message) {
        while (true) {
            System.out.print(message);
            try {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    public static Integer getValidInteger(String message) {
        while (true) {
            System.out.print(message);
            try {
                Integer value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }
    }

    public static Long getValidLong(String message) {
        while (true) {
            System.out.print(message);
            try {
                Long value = scanner.nextLong();
                scanner.nextLine();
                return value;
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a whole number.");
                scanner.nextLine();
            }
        }
    }

    public static double getValidDouble(String message) {
        while (true) {
            System.out.print(message);
            try {
                double value = scanner.nextDouble();
                scanner.nextLine(); // consume leftover newline
                return value;
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid decimal number.");
                scanner.nextLine(); // clear invalid input
            }
        }
    }

}
