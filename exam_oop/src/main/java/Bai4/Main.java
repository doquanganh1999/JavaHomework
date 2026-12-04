package Bai4;

public class Main {
    public static void main(String[] args) {
        Laptop laptop = new Laptop("LT01", 80);
        Desktop desktop = new Desktop("DT02", 2);
        System.out.println(laptop.getAssetCode());
        System.out.println(laptop.getBatteryPercent()+"%");
        System.out.println(desktop.getAssetCode());
        System.out.println(desktop.getMonitorCount()+" màn hình");
    }
}
