package Baitap7;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int sum = 0;

        for (int number = 1; number <= n; number++) {
            sum += number;
        }

        System.out.println("Tong: " + sum);

        scanner.close();
    }
}
