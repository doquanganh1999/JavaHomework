package Baitap2;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        scanner.useLocale(Locale.US);

        double length = scanner.nextDouble();
        double width = scanner.nextDouble();

        double perimeter = (length + width) * 2;
        double area = length * width;

        System.out.printf(Locale.US, "Chu vi: %.2f%n", perimeter);
        System.out.printf(Locale.US, "Dien tich: %.2f%n", area);

        scanner.close();
    }
}
