package inputvalidation;

import java.util.Scanner;

public class BooleanInputValidation {

    private static final Scanner scanner = new Scanner(System.in);

    public static boolean getValidBoolean(String message) {
        while (true) {
            System.out.print(message + " (true/false): ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("true")) {
                return true;
            } else if (input.equalsIgnoreCase("false")) {
                return false;
            } else {
                System.out.println("Invalid input! Please enter 'true' or 'false'.");
            }
        }
    }
}