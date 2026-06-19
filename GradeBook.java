class Student {
    private String name;
    private int rollNumber;
    private int[] marks;

    Student(String name, int rollNumber, int[] marks) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.marks = marks;
    }

    String getName() {
        return name;
    }

    void setName(String name) {
        this.name = name;
    }

    int getRollNumber() {
        return rollNumber;
    }

    void setRollNumber(int rollNumber) {
        this.rollNumber = rollNumber;
    }

    int[] getMarks() {
        return marks;
    }

    void setMarks(int[] marks) {
        this.marks = marks;
    }

    double calculateAverage() {
        int total = 0;
        for (int i = 0; i < marks.length; i++) {
            total = total + marks[i];
        }
        return (double) total / marks.length;
    }
}

class GraduateStudent extends Student {
    private String thesisTopic;

    GraduateStudent(String name, int rollNumber, int[] marks, String thesisTopic) {
        super(name, rollNumber, marks);
        this.thesisTopic = thesisTopic;
    }

    void printThesisTitle() {
        System.out.println(getName() + "'s thesis topic: " + thesisTopic);
    }
}

public class GradeBook {
    public static void main(String[] args) {
        int[] marks1 = {80, 75, 90};
        Student student1 = new Student("Anita Rai", 1, marks1);
        System.out.println(student1.getName() + " average: " + student1.calculateAverage());

        int[] marks2 = {88, 92, 79, 95};
        GraduateStudent student2 = new GraduateStudent("Bikash Shrestha", 2, marks2, "Machine Learning in Healthcare");
        System.out.println(student2.getName() + " average: " + student2.calculateAverage());
        student2.printThesisTitle();
    }
}
