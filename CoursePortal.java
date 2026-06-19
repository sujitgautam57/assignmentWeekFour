class Course {
    private String title;
    private int duration;
    private String instructor;

    Course(String title, int duration, String instructor) {
        this.title = title;
        this.duration = duration;
        this.instructor = instructor;
    }

    String getTitle() {
        return title;
    }

    int getDuration() {
        return duration;
    }

    String getInstructor() {
        return instructor;
    }

    void getCourseInfo() {
        System.out.println("Course: " + title + ", Duration: " + duration + " hours, Instructor: " + instructor);
    }
}

class LiveCourse extends Course {
    private String scheduleTime;

    LiveCourse(String title, int duration, String instructor, String scheduleTime) {
        super(title, duration, instructor);
        this.scheduleTime = scheduleTime;
    }

    void getCourseInfo() {
        System.out.println("Live Course: " + getTitle() + ", Duration: " + getDuration() + " hours, Instructor: " + getInstructor() + ", Schedule: " + scheduleTime);
    }
}

class RecordedCourse extends Course {
    private int videoCount;

    RecordedCourse(String title, int duration, String instructor, int videoCount) {
        super(title, duration, instructor);
        this.videoCount = videoCount;
    }

    void getCourseInfo() {
        System.out.println("Recorded Course: " + getTitle() + ", Duration: " + getDuration() + " hours, Instructor: " + getInstructor() + ", Videos: " + videoCount);
    }
}

public class CoursePortal {
    public static void main(String[] args) {
        LiveCourse course1 = new LiveCourse("Java Basics", 20, "Mr. Sharma", "Mon-Wed 6 PM");
        RecordedCourse course2 = new RecordedCourse("Python for Beginners", 15, "Ms. Karki", 25);

        course1.getCourseInfo();
        course2.getCourseInfo();
    }
}
