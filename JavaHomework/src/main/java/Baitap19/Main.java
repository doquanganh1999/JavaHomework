package Baitap19;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        scanner.close();

        String result = "";
        for(int i = a; i<=b ;i++){
            if(isPalindrome(i)) result = result + i + " "; 
        }
        if(result == "") result = "KHONG CO";
        System.out.println(result);
    }

    static boolean isPalindrome(int number) {
        String l2r="", r2l="";
        if(number == 0) return true;
        while (number!=0) {
            l2r = ""+(number%10)+l2r;
            r2l += (number%10);
            number/=10;
        }
        if(l2r.trim().equals(r2l.trim())) return true;
        else return false;
    }
}
