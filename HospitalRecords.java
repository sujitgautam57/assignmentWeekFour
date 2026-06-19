class Patient {
    private String name;
    private int age;

    Patient(String name, int age) {
        this.name = name;
        this.age = age;
    }

    String getName() {
        return name;
    }

    void setName(String name) {
        this.name = name;
    }

    int getAge() {
        return age;
    }

    void setAge(int age) {
        this.age = age;
    }

    void getTreatmentPlan() {
        System.out.println(name + " has a general checkup scheduled.");
    }
}

class InPatient extends Patient {
    private int roomNumber;

    InPatient(String name, int age, int roomNumber) {
        super(name, age);
        this.roomNumber = roomNumber;
    }

    int getRoomNumber() {
        return roomNumber;
    }

    void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    void getTreatmentPlan() {
        System.out.println(getName() + " is admitted in room " + roomNumber + " for full treatment and daily monitoring.");
    }
}

class OutPatient extends Patient {
    private String appointmentDate;

    OutPatient(String name, int age, String appointmentDate) {
        super(name, age);
        this.appointmentDate = appointmentDate;
    }

    String getAppointmentDate() {
        return appointmentDate;
    }

    void setAppointmentDate(String appointmentDate) {
        this.appointmentDate = appointmentDate;
    }

    void getTreatmentPlan() {
        System.out.println(getName() + " has an outpatient visit scheduled on " + appointmentDate + ".");
    }
}

public class HospitalRecords {
    public static void main(String[] args) {
        InPatient patient1 = new InPatient("Ram Gurung", 45, 204);
        OutPatient patient2 = new OutPatient("Sita Thapa", 30, "2026-07-01");

        patient1.getTreatmentPlan();
        patient2.getTreatmentPlan();
    }
}
