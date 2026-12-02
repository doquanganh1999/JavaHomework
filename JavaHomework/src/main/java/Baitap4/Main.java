package Baitap4;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int number = scanner.nextInt();

        if (number % 2 == 0) {
            System.out.println("So chan");
        } else {
            System.out.println("So le");
        }

        scanner.close();
    }
}
