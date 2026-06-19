class SmartDevice {
    protected String brand;
    protected String model;
    
    public SmartDevice(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }
    
    public void turnOn() {
        System.out.println(brand + " " + model + " is turning on...");
    }
    
    public void turnOff() {
        System.out.println(brand + " " + model + " is turning off...");
    }
}

class SmartPhone extends SmartDevice {
    private int batteryLife;
    
    public SmartPhone(String brand, String model, int batteryLife) {
        super(brand, model);
        this.batteryLife = batteryLife;
    }
    
    @Override
    public void turnOn() {
        System.out.println(brand + " " + model + " smartphone is booting up Android...");
        System.out.println("Battery level: " + batteryLife + "%");
    }
    
    @Override
    public void turnOff() {
        System.out.println(brand + " " + model + " smartphone is shutting down...");
    }
}

class SmartWatch extends SmartDevice {
    private boolean isCharging;
    
    public SmartWatch(String brand, String model, boolean isCharging) {
        super(brand, model);
        this.isCharging = isCharging;
    }
    
    @Override
    public void turnOn() {
        System.out.println(brand + " " + model + " smartwatch is waking up...");
        if (isCharging) {
            System.out.println("Charging status: Connected to charger");
        }
    }
    
    @Override
    public void turnOff() {
        System.out.println(brand + " " + model + " smartwatch is entering sleep mode...");
    }
}

public class SmartDevices {
    public static void main(String[] args) {
        // Runtime polymorphism
        SmartDevice phone = new SmartPhone("Apple", "iPhone 15", 85);
        SmartDevice watch = new SmartWatch("Samsung", "Galaxy Watch 6", true);
        
        SmartDevice[] devices = {phone, watch};
        
        for (SmartDevice device : devices) {
            device.turnOn();
            device.turnOff();
            System.out.println();
        }
    }
}