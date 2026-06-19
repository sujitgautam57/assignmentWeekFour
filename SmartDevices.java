class SmartDevice {
    String brand;
    String model;

    SmartDevice(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    void turnOn() {
        System.out.println(brand + " " + model + " is turning on.");
    }

    void turnOff() {
        System.out.println(brand + " " + model + " is turning off.");
    }
}

class SmartPhone extends SmartDevice {
    SmartPhone(String brand, String model) {
        super(brand, model);
    }

    void turnOn() {
        System.out.println(brand + " " + model + " phone powering on, loading home screen.");
    }

    void turnOff() {
        System.out.println(brand + " " + model + " phone shutting down, saving open apps.");
    }
}

class SmartWatch extends SmartDevice {
    SmartWatch(String brand, String model) {
        super(brand, model);
    }

    void turnOn() {
        System.out.println(brand + " " + model + " watch waking up, showing watch face.");
    }

    void turnOff() {
        System.out.println(brand + " " + model + " watch going to sleep mode.");
    }
}

public class SmartDevices {
    public static void main(String[] args) {
        SmartDevice phone = new SmartPhone("Samsung", "Galaxy S24");
        SmartDevice watch = new SmartWatch("Apple", "Watch Series 9");

        phone.turnOn();
        phone.turnOff();

        watch.turnOn();
        watch.turnOff();
    }
}
