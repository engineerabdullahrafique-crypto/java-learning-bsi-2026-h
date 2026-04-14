package inputvalidation;

import java.util.Scanner;

public class ProductIdValidation {

    private static final Scanner scanner = new Scanner(System.in);

    public static String getValidProductId(String message) {
        while (true) {
            System.out.print(message);
            String input = scanner.nextLine();

            if (input.matches("P\\d{3}")) {
                return input;
            } else {
                System.out.println("Invalid Product ID! Format should be like P001, P123.");
            }
        }
    }
}
