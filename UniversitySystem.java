class Person {
    private String name;
    private int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    String getName() {
        return name;
    }

    int getId() {
        return id;
    }

    void getRoleDetails() {
        System.out.println("Person: " + name + ", ID: " + id);
    }
}

class Student extends Person {
    private String program;

    Student(String name, int id, String program) {
        super(name, id);
        this.program = program;
    }

    void getRoleDetails() {
        System.out.println("Student: " + getName() + ", ID: " + getId() + ", Program: " + program);
    }
}

class Teacher extends Person {
    private String subject;

    Teacher(String name, int id, String subject) {
        super(name, id);
        this.subject = subject;
    }

    void getRoleDetails() {
        System.out.println("Teacher: " + getName() + ", ID: " + getId() + ", Subject: " + subject);
    }
}

class Admin extends Person {
    private String department;

    Admin(String name, int id, String department) {
        super(name, id);
        this.department = department;
    }

    void getRoleDetails() {
        System.out.println("Admin: " + getName() + ", ID: " + getId() + ", Department: " + department);
    }
}

public class UniversitySystem {
    public static void main(String[] args) {
        Person[] people = new Person[3];
        people[0] = new Student("Nisha Adhikari", 1, "Computer Science");
        people[1] = new Teacher("Mr. Bhattarai", 2, "Mathematics");
        people[2] = new Admin("Mrs. Joshi", 3, "Finance");

        for (int i = 0; i < people.length; i++) {
            people[i].getRoleDetails();
        }
    }
}