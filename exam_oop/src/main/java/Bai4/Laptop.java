package Bai4;

public class Laptop extends Computer{
    private int batteryPercent;

    public Laptop(String assetCode, int batteryPercent) {
        super(assetCode);
        this.batteryPercent = batteryPercent;
    }

    public int getBatteryPercent() {
        return batteryPercent;
    }

    public void setBatteryPercent(int batteryPercent) {
        this.batteryPercent = batteryPercent;
    }
    
}
