package Baitap18;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int balance = scanner.nextInt();
        int n = scanner.nextInt();
        for(int i = 0 ; i < n ; i++){
            int withdrawal = scanner.nextInt();
            if(withdrawal>balance || balance < 50000 || withdrawal % 50000 != 0) System.out.println("TU CHOI");
            else{
                balance -= withdrawal;
                System.out.println("OK");
            }
        }
        scanner.close();
    }
}
