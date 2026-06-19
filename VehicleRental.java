class Vehicle {
    protected String plateNumber;
    protected double baseRate;
    
    public Vehicle(String plateNumber, double baseRate) {
        this.plateNumber = plateNumber;
        this.baseRate = baseRate;
    }
    
    public double calculateRental(int days) {
        return baseRate * days;
    }
    
    public String getPlateNumber() {
        return plateNumber;
    }
}

class Car extends Vehicle {
    public Car(String plateNumber, double baseRate) {
        super(plateNumber, baseRate);
    }
    
    @Override
    public double calculateRental(int days) {
        return baseRate * days;
    }
}

class Truck extends Vehicle {
    private double loadFee;
    
    public Truck(String plateNumber, double baseRate, double loadFee) {
        super(plateNumber, baseRate);
        this.loadFee = loadFee;
    }
    
    @Override
    public double calculateRental(int days) {
        return (baseRate * days) + loadFee;
    }
}

class Bike extends Vehicle {
    private static final double FIXED_RATE = 20.0;
    
    public Bike(String plateNumber) {
        super(plateNumber, FIXED_RATE);
    }
    
    @Override
    public double calculateRental(int days) {
        return FIXED_RATE;  // Fixed rate regardless of days
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Vehicle[] vehicles = {
            new Car("ABC-123", 50),
            new Truck("XYZ-789", 80, 100),
            new Bike("BIKE-01")
        };
        
        int rentalDays = 5;
        
        System.out.println("Vehicle Rental Cost for " + rentalDays + " days:\n");
        for (Vehicle vehicle : vehicles) {
            double cost = vehicle.calculateRental(rentalDays);
            System.out.println("Plate: " + vehicle.getPlateNumber());
            System.out.println("Type: " + vehicle.getClass().getSimpleName());
            System.out.printf("Rental Cost: $%.2f\n", cost);
        }
    }
}
