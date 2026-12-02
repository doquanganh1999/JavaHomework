package Baitap8;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();
        int digitCount = 1;

        while (number <= -10 || number >= 10) {
            number /= 10;
            digitCount++;
        }
        System.out.println("So chu so: " + digitCount);

        scanner.close();
    }
}
