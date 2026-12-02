package Baitap9;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int first = scanner.nextInt();
        int second = scanner.nextInt();
        int third = scanner.nextInt();
        
        int max = findMax(first, second, third);
        System.out.println("So lon nhat: " + max);

        scanner.close();
    }

    static int findMax(int first, int second, int third) {
        int max = first;

        if (second > max) {
            max = second;
        }
        
        if (third > max) {
            max = third;
        }

        return max;
    }
}
