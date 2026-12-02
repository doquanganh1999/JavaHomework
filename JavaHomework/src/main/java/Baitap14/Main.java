package Baitap14;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        System.out.println(toBinaryString(n));
        scanner.close();
    }
    static String toBinaryString(int number){
        String out = "";
        while(number >= 2){
            out = ""+(number%2)+out;
            number /= 2;
        }
        if(number < 2) out = ""+number+out;
        return out;
    }
}
