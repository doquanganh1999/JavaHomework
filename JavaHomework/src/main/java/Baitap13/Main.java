package Baitap13;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int number = scanner.nextInt();
        int odd = 0;
        int even = 0;

        if (number == 0) {
            System.out.println("1 \n0");
            scanner.close();
            return;
        }
        while (number != 0) {
            int digit = number % 10;
            if (digit % 2 == 0) {
                even++;
            } else{
                odd++;
            }
            number /= 10;
        }

        System.out.println(even);
        System.out.println(odd);
        scanner.close();
    }
}
