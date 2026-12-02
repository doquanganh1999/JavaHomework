package com.dqa;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //Viết thêm bằng A.I và tự viết không được thầy yêu cầu làm
        menu(args);
    }

    private static void menu(String[] args) {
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
            menu(args);
        } else {
            System.out.println("Bai " + chose + " " + exercises[chose - 1]);
            runMainEach(chose, args);
        }
        scanner.close();
    }

    private static void runMainEach(int i, String[] args) {
        String className = "Baitap" + i + ".Main";
        try {
            Class<?> mainClass = Class.forName(className);
            mainClass.getMethod("main", String[].class).invoke(null, (Object) args);
        } catch (ReflectiveOperationException e) {
            System.err.println("Could not run " + className + ": " + e.getMessage());
        }
    }
}