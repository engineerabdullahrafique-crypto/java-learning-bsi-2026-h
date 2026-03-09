public class Main {

    public static void checkPrimeNumber(int number) {
        boolean check = true;
        if (number < 1) {
            System.out.println("\n" + number + " Is Not A Prime Number");
        }

        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                check = false;
                break;
            }
        }
        if (check) {
            System.out.println("\n" + (number) + " Is Prime Number");
        } else {
            System.out.println("\n" + (number) + " Is Not A Prime Number");
        }
    }

    public static void countPrimeNumber(int number) {
        int count = 0;
//        boolean check = true;
        for (int i = 2; i < number; i++) {
            boolean check = true;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    check = false;
                }
            }
            if (check) {
                count++;
            }
        }
        System.out.println("\nTotal Prime Numbers: " + count);
    }

    public static void main(String[] args) {
        countPrimeNumber(900);
        checkPrimeNumber(9);
    }
}
