package Baitap10;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();

        if (n < 2) {
            System.out.println("Khong co so nguyen to");
            scanner.close();
            return;
        }
        for (int number = 2; number <= n; number++) {
            if (isPrime(number)) {
                System.out.println(number);
            }
        }

        scanner.close();
    }

    static boolean isPrime(int number) {
        if (number < 2) {
            return false;
        }

        for (int divisor = 2; divisor*divisor <= number; divisor++) {
            if (number % divisor == 0) {
                return false;
            }
        }

        return true;
    }
}
