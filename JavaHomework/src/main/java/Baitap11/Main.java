package Baitap11;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();
        int h = (m+59)/60;
        int p = 0;
        if(h<=2){
            p = h*5000;
            System.out.println(p);
        }
        if(h>2){
            p = 10000 + (h-2)*3000;
            if(p>30000) System.out.println(30000);
            else System.out.println(p);
        }
        scanner.close();
    }
}
