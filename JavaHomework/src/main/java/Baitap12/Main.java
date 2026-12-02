package Baitap12;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long f = scanner.nextLong();
        long s = scanner.nextLong();
        long gcd = gcd(f,s);
        long lcm = lcm(f,s);
        System.out.println(gcd);
        System.out.println(lcm);
        scanner.close();
    }
    static long gcd(long first, long second){
        while (second != 0) {
            long tmp = first % second;
            first = second;
            second = tmp;
        }
        return Math.abs(first);
    }
    static long lcm(long first, long second) {
        if(first == 0 || second == 0) return 0;
        long out = (first * second) / gcd(first, second);
        return out;
    }
}
