package Examples;

public class AbstractionDemo {
    public static void main(String[] args) {
        start(new Lamp("3183918398"));
        start(new Projector("2393964574"));
    }

    private static void start(Device device) {
        System.out.println(device.getSerialNumber());
        device.turnOn();
    }
}

interface Switchable {
    void turnOn();
}

abstract class Device implements Switchable {
    private String serialNumber;

    public Device(String serialNumber) {
        this.serialNumber = serialNumber;
    }

    @Override
    public abstract void turnOn();

    public String getSerialNumber() {
        return serialNumber;
    }
}

class Lamp extends Device {
    
    public Lamp(String serialNumber) {
        super(serialNumber);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void turnOn() {
        System.out.println("Lamp is on");
    }

}

class Projector extends Device {
    public Projector(String serialNumber) {
        super(serialNumber);
        //TODO Auto-generated constructor stub
    }

    @Override
    public void turnOn() {
        System.out.println("Projector is warming up");
    }
}
