package Lecture_8;

public class Student {
    private String name;
    private double gpa;
    private String major;

    public Student() {
        this.name = "";
        this.gpa = 0.0;
        this.major = "";
    }

    public Student(String name) {
        this.name = name;
        this.gpa = 0.0;
        this.major = "";
    }

    public static void main(String[] args) {
        Object studentId = 7654321;
        String studentName = "John Doe";
        Double studentGPA = 3.64;
        String studentMajor = "Computer Science";
    }

    public void addCourse(double grade) {
        if (grade < 0.0 || grade > 4.0) {
            throw new IllegalArgumentException("Grade points must be between 0.0 and 4.0 Received: " + grade);
        }
        this.gpa += grade;
    }
}
