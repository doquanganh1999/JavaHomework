package Baitap17;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int day = scanner.nextInt();
        int month = scanner.nextInt();
        int year = scanner.nextInt();

        if (isValid(day, month, year)) {
            if (isValid((day) + 1, month, year))
                System.out.println("" + (day + 1) + "/" + month + "/" + year);
            else if (isValid(1, (month + 1), year))
                System.out.println("1" + "/" + (month + 1) + "/" + year);
            else
                System.out.println("1/1/" + (year + 1));
        } else
            System.out.println("INVALID");
        scanner.close();
    }

    static boolean isValid(int day, int month, int year) {
        if (year < 1900 || year > 2099)
            return false;
        switch (month) {
            case 1: {
                if (day < 1 || day > 31)
                    return false;
            }
                break;
            case 2: {
                if (isLeafYear(year)) {
                    if (day < 1 || day > 29)
                        return false;
                } else {
                    if (day < 1 || day > 28)
                        return false;
                }
            }
                break;
            case 3: {
                if (day < 1 || day > 31)
                    return false;
            }
                break;
            case 4: {
                if (day < 1 || day > 30)
                    return false;
            }
                break;
            case 5: {
                if (day < 1 || day > 31)
                    return false;
            }
                break;
            case 6: {
                if (day < 1 || day > 30)
                    return false;
            }
                break;
            case 7: {
                if (day < 1 || day > 31)
                    return false;
            }
                break;
            case 8: {
                if (day < 1 || day > 31)
                    return false;
            }
                break;
            case 9: {
                if (day < 1 || day > 30)
                    return false;
            }
                break;
            case 10: {
                if (day < 1 || day > 31)
                    return false;
            }
                break;
            case 11: {
                if (day < 1 || day > 30)
                    return false;
            }
                break;
            case 12: {
                if (day < 1 || day > 31)
                    return false;
            }
                break;
            default:
                return false;
        }
        return true;
    }

    static boolean isLeafYear(int year) {
        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))
            return true;
        return false;
    }
}
