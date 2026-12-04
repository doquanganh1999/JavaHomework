package Bai4;

public class Desktop extends Computer{
    private int monitorCount;

    public int getMonitorCount() {
        return monitorCount;
    }

    public void setMonitorCount(int monitorCount) {
        this.monitorCount = monitorCount;
    }

    public Desktop(String assetCode, int monitorCount) {
        super(assetCode);
        this.monitorCount = monitorCount;
    }
    
}
