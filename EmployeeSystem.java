class Employee {
    private String name;
    private int id;
    private double baseSalary;

    Employee(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    String getName() {
        return name;
    }

    int getId() {
        return id;
    }

    double getBaseSalary() {
        return baseSalary;
    }

    double calculateSalary() {
        return baseSalary;
    }
}

class Manager extends Employee {
    private double bonus;

    Manager(String name, int id, double baseSalary, double bonus) {
        super(name, id, baseSalary);
        this.bonus = bonus;
    }

    double calculateSalary() {
        return getBaseSalary() + bonus;
    }
}

class Developer extends Employee {
    private double overtimeHours;
    private double rate;

    Developer(String name, int id, double baseSalary, double overtimeHours, double rate) {
        super(name, id, baseSalary);
        this.overtimeHours = overtimeHours;
        this.rate = rate;
    }

    double calculateSalary() {
        return getBaseSalary() + (overtimeHours * rate);
    }
}

public class EmployeeSystem {
    public static void main(String[] args) {
        Manager manager = new Manager("Sarah Lee", 101, 50000, 8000);
        Developer developer = new Developer("Tom Hill", 102, 40000, 15, 200);

        System.out.println(manager.getName() + " salary: " + manager.calculateSalary());
        System.out.println(developer.getName() + " salary: " + developer.calculateSalary());
    }
}
