package Baitap20;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int sum = 0;
        for(int i =0; i<n;i++){
            int m = scanner.nextInt();
            sum += tinhTienTungKien(m);
        }
        System.out.println(sum);
        if(sum >= 100000) System.out.println(sum*9/10);
        else System.out.println(sum);
        scanner.close();
    }

    static int tinhTienTungKien(int mass){
        if(mass <= 2) return 15000;
        else{
            if(mass <=5) return 15000 + (mass - 2)*6000;
            else return 33000 + (mass -5)*4000;
        }
    }
}
