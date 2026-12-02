package Baitap16;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n, cnt = 0, sum = 0, max = 0;
        do {
            n = scanner.nextInt();
            if (n >= 0 && n <= 10) {
                cnt++;
                sum += n;
                if (n > max)
                    max = n;
            }
        } while (n != -1);
        if (cnt == 0) {
            System.out.println("KHONG CO DIEM");
        } else {
            System.out.println(cnt);
            System.out.println(max);
            System.out.printf(Locale.US, "%.2f%n", (float) sum / cnt);
        }
        scanner.close();
    }
}
