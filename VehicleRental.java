class Vehicle {
    String plateNumber;
    double baseRate;

    Vehicle(String plateNumber, double baseRate) {
        this.plateNumber = plateNumber;
        this.baseRate = baseRate;
    }

    double calculateRental(int days) {
        return baseRate * days;
    }
}

class Car extends Vehicle {
    Car(String plateNumber, double baseRate) {
        super(plateNumber, baseRate);
    }

    double calculateRental(int days) {
        return baseRate * days;
    }
}

class Truck extends Vehicle {
    double loadFee;

    Truck(String plateNumber, double baseRate, double loadFee) {
        super(plateNumber, baseRate);
        this.loadFee = loadFee;
    }

    double calculateRental(int days) {
        return (baseRate * days) + loadFee;
    }
}

class Bike extends Vehicle {
    double fixedRate;

    Bike(String plateNumber, double baseRate, double fixedRate) {
        super(plateNumber, baseRate);
        this.fixedRate = fixedRate;
    }

    double calculateRental(int days) {
        return fixedRate;
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Vehicle car = new Car("CAR-001", 50);
        Vehicle truck = new Truck("TRK-002", 80, 100);
        Vehicle bike = new Bike("BIK-003", 20, 150);

        System.out.println("Car rental for 3 days: " + car.calculateRental(3));
        System.out.println("Truck rental for 3 days: " + truck.calculateRental(3));
        System.out.println("Bike rental (fixed rate): " + bike.calculateRental(3));
    }
}
