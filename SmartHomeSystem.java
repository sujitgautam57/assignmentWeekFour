class Device {
    String deviceName;

    Device(String deviceName) {
        this.deviceName = deviceName;
    }

    void operate() {
        System.out.println(deviceName + " is operating.");
    }
}

class Light extends Device {
    Light(String deviceName) {
        super(deviceName);
    }

    void operate() {
        System.out.println(deviceName + " turns on, room is now lit.");
    }
}

class Thermostat extends Device {
    int temperature;

    Thermostat(String deviceName, int temperature) {
        super(deviceName);
        this.temperature = temperature;
    }

    void operate() {
        System.out.println(deviceName + " sets temperature to " + temperature + " degrees.");
    }
}

class SecurityCamera extends Device {
    SecurityCamera(String deviceName) {
        super(deviceName);
    }

    void operate() {
        System.out.println(deviceName + " starts recording the entrance.");
    }
}

public class SmartHomeSystem {
    public static void main(String[] args) {
        Device[] devices = new Device[3];
        devices[0] = new Light("Living Room Light");
        devices[1] = new Thermostat("Main Thermostat", 22);
        devices[2] = new SecurityCamera("Front Door Camera");

        for (int i = 0; i < devices.length; i++) {
            devices[i].operate();
        }
    }
}
