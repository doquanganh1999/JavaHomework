package com.homework;

import java.lang.reflect.Method;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Mỗi bài 1 hàm
        try {
            menu();
        } catch (Exception e) {
            System.out.println("Khong the chay menu");
            e.printStackTrace();
        }
    }

    public static void menu() throws Exception {
        String[] exercises = {
                "In thong tin sinh vien",
                "Tinh chu vi va dien tich hinh chu nhat",
                "Doi giay sang gio phut giay",
                "Kiem tra so chan hoac le",
                "Xep loai theo diem",
                "Hien thi ten thu trong tuan",
                "Tinh tong cac so tu 1 den n",
                "Dem so chu so cua mot so nguyen",
                "Tim so lon nhat trong ba so",
                "Liet ke cac so nguyen to",
                "Tinh tien gui xe",
                "Tim uoc chung va boi chung",
                "Dem chu so chan va le",
                "Doi so thap phan sang nhi phan",
                "Phan tich thanh thua so nguyen to",
                "Doc diem den khi gap gia tri dung",
                "Tinh ngay ke tiep",
                "Mo phong rut tien ATM",
                "Tim so doi xung trong mot doan",
                "Tinh cuoc van chuyen nhieu kien hang"
        };
        System.out.println("Danh sach bai tap tu 1 den 20");
        for (int i = 0; i < exercises.length; i++) {
            String s = (i + 1) + ". " + exercises[i];
            System.out.println(s);
        }
        System.out.println("Chon tu 1 den 20 de chay tung bai hoac 0 de thoat");
        Scanner scanner = new Scanner(System.in);
        int chose = scanner.nextInt();
        if (chose == 0) {
            System.exit(0);
        }
        if (chose < 0 || chose > 20) {
            System.out.println("Vui long chon lai");
            menu();
        } else {
            System.out.println("Bai " + chose + " " + exercises[chose - 1]);
            Method m = Main.class.getDeclaredMethod("baitap" + chose);
            m.setAccessible(true);
            m.invoke(null);
            // pause();
            // menu();
        }
        scanner.close();
    }

    private static void pause() {
        System.out.println("Nhan phim Enter de quay lai menu");
        Scanner sc = new Scanner(System.in);
        sc.nextLine();
    }

    private static void baitap1() {
        String name = "Nguyen Van An";
        int age = 19;
        boolean isStudying = true;
        System.out.println("Thong tin cua " + name + ":");
        System.out.println("Ho ten: " + name);
        System.out.println("Tuoi: " + age);
        System.out.println("Dang hoc: " + isStudying + (isStudying ? " (dung)" : " (sai)"));
    }

    private static void baitap2() {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);
        System.out.print("Nhap chieu dai: ");
        double len = sc.nextDouble();
        System.out.print("Nhap chieu rong: ");
        double wid = sc.nextDouble();
        System.out.printf(Locale.US, "Chu vi: %.2f%n", (2 * (len + wid)));
        System.out.printf(Locale.US, "Dien tich: %.2f%n", (len * wid));
    }

    private static void baitap3() {
        Scanner sc = new Scanner(System.in);
        int totalsecond = sc.nextInt();
        int hours = totalsecond / 3600;
        int minutes = totalsecond % 3600 / 60;
        int second = totalsecond % 3600 % 60;
        System.out.println(hours + " gio " + minutes + " phut " + second + " giay");
    }

    private static void baitap4() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println((n % 2 == 0) ? n + " la so chan" : n + " la so le");
    }

    private static void baitap5() {
        Scanner sc = new Scanner(System.in);
        double score = sc.nextDouble();
        if (score < 0 || score > 10) {
            System.out.println("Diem khong hop le");
        } else if (score >= 8) {
            System.out.println("Gioi");
        } else if (score >= 6.5) {
            System.out.println("Kha");
        } else if (score >= 5) {
            System.out.println("Trung binh");
        } else {
            System.out.println("Yeu");
        }
    }

    private static void baitap6() {
        Scanner scanner = new Scanner(System.in);
        int day = scanner.nextInt();
        String dayName;
        switch (day) {
            case 2:
                dayName = "Thu Hai";
                break;
            case 3:
                dayName = "Thu Ba";
                break;
            case 4:
                dayName = "Thu Tu";
                break;
            case 5:
                dayName = "Thu Nam";
                break;
            case 6:
                dayName = "Thu Sau";
                break;
            case 7:
                dayName = "Thu Bay";
                break;
            case 8:
                dayName = "Chu Nhat";
                break;
            default:
                dayName = "Ngay khong hop le";
                break;
        }
        System.out.println(dayName);
    }

    private static void baitap7() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        long sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println(sum);
    }

    private static void baitap8() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int count = 1;
        while (n < -10 || n > 10) {
            count++;
            n /= 10;
        }
        System.out.println("So chu so cua " + n + " la: " + count);
    }

    private static void baitap9() {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        int max = a;
        if (b > max) {
            max = b;
        }
        if (c > max) {
            max = c;
        }
        System.out.println("So lon nhat la: " + max);
    }

    private static void baitap10() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        if (n < 2) {
            System.out.println("Khong co so nguyen to");
            return;
        }
        for (int i = 2; i <= n; i++) {
            boolean isPrime = true;
            for (int j = 2; j * j <= i; j++) {
                if (i % j == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println(i);
            }
        }
    }

    private static void baitap11() {
        Scanner scanner = new Scanner(System.in);
        int m = scanner.nextInt();
        int h = (m + 59) / 60;
        int fee = 0;
        if (h <= 2) {
            fee = h * 5000;
        } else {
            fee = 2 * 5000 + (h - 2) * 3000;
        }
        if (fee > 30000) {
            fee = 30000;
        }
        System.out.println(fee);
    }

    private static void baitap12() {
        Scanner scanner = new Scanner(System.in);
        long a = scanner.nextLong();
        long b = scanner.nextLong();
        long gcd = gcd(a, b);
        long lcm = a * b / gcd;
        System.out.println(gcd);
        System.out.println(lcm);
    }

    private static long gcd(long a, long b) {
        long gcd = Math.abs(b);
        while (gcd != 0) {
            gcd = a % b;
            a = b;
            b = gcd;
        }
        gcd = Math.abs(a);
        return gcd;
    }

    private static void baitap13() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int evenCount = 0;
        int oddCount = 0;
        if (n == 0) evenCount = 1;
        while (n != 0) {
            int digit = n % 10;
            if (digit % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
            n /= 10;
        }
        System.out.println("So chu so chan: " + evenCount);
        System.out.println("So chu so le: " + oddCount);
    }
    
    private static void baitap14() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        String binary = "";
        if (n == 0) {
            binary = "0";
        }
        while (n > 0) {
            binary = (n % 2) + binary;
            n /= 2;
        }
        System.out.println(binary);
    }

    private static void baitap15() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int i = 2;
        while (i <= n) {
            if (n % i == 0) {
                System.out.print(i + " ");
                n /= i;
            } else {
                i++;
            }
        }
    }

    private static void baitap16() {
        Scanner scanner = new Scanner(System.in);
        int cnt = 0, max=0, sum = 0;
        while (true) {
            int score = scanner.nextInt();
            if(score == -1){
                break;
            }
            if(score >= 0 && score <=10){
                cnt++;
                sum += score;
                if(score > max){
                    max = score;
                }
            }
        }
        if(cnt == 0){
            System.out.println("Khong co diem hop le");
        } else {
            float avg = (float) sum / cnt;
            System.out.println(cnt);
            System.out.println(max);
            System.out.println(avg);
        }
        scanner.close();
    }

    private static void baitap17() {
        Scanner scanner = new Scanner(System.in);
        int day = scanner.nextInt();
        int month = scanner.nextInt();
        int year = scanner.nextInt();
        int[] daysInMonth = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if (month == 2 && isLeapYear(year)) {
            daysInMonth[1] = 29;
        }
        if(day < 1 || day > daysInMonth[month - 1] || month < 1 || month > 12 || year < 1900 || year > 2099) {
            System.out.println("INVALID");
            return;
        }
        day++;
        if (day > daysInMonth[month - 1]) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }
        System.out.printf("%02d/%02d/%04d%n", day, month, year);
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    private static void baitap18() {
        Scanner scanner = new Scanner(System.in);
        int balance = scanner.nextInt();
        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            int withdraw = scanner.nextInt();
            if (withdraw <= balance && withdraw % 50000 == 0) {
                System.out.println("OK");
                balance -= withdraw;
            } else {
                System.out.println("TU CHOI");
            }
        }
        scanner.close();
    }

    private static void baitap19() {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int count = 0;
        for (int i = a; i <= b; i++) {
            int original = i;
            int reversed = 0;
            while (original != 0) {
                int digit = original % 10;
                reversed = reversed * 10 + digit;
                original /= 10;
            }
            if (i == reversed) {
                System.out.print(i+" ");
                count++;
            }
        }
        if(count == 0){
            System.out.println("KHONG CO");
        }
    }

    private static void baitap20() {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int sum = 0;
        int sum90pc = 0;
        for (int i = 0; i<n; i++) {
            int weight = scanner.nextInt();
            if(weight <= 2) {
                sum += weight * 15000;
            } else if(weight <= 5) {
                sum += 30000 + (weight - 2) * 6000;
            }else {
                sum += 48000 + (weight - 5) * 4000;
            }
        }
        System.out.println(sum);
        if(sum > 100000) {
            sum90pc = (int)(sum * 0.9);
            System.out.println(sum90pc);
        } else {
            System.out.println(sum);
        }
    }
}