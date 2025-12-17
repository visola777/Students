class Student {
    String name;
    Student(String name) { this.name = name; }
}

class Course {
    String title;
    Student student;

    Course(String title, Student student) {
        this.title = title;
        this.student = student;
    }

    void info() {
        System.out.println(student.name + " enrolled in " + title);
    }
}

public class SchoolApp {
    public static void main(String[] args) {
        Student s = new Student("Ali");
        Course c = new Course("Java", s);
        c.info();
    }
}
