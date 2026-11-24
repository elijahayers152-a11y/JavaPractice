package Assignment_7;

public class student {
    private String name;
    private double totalGradePoints;
    private int totalCourses;

    public student(String name) {
        this.name = name;
        this.totalGradePoints = 0.0;
        this.totalCourses = 0;
    }

    public static void main(String[] args) {
        student s = new student("Alice");
        s.addCourse(4.0);
        s.addCourse(3.5);
        System.out.println(s);
    }

    public String getName() {
        return this.name;
    }

    public void addCourse(double gradePoints) {
        if (gradePoints < 0.0 || gradePoints > 4.0) {
            throw new IllegalArgumentException("Grade points must be between 0.0 and 4.0 Recieved: " + gradePoints);
        }
        this.totalGradePoints += gradePoints;
        this.totalCourses++;
    }

    public String toString() {
        return "Student[Name: " + name + ", Total Grade Points: " + totalGradePoints + ", Courses: " + totalCourses + ", GPA: " + String.format("%.2f", getGPA()) + "]";
    }

    private double getGPA() {
        if (this.totalCourses == 0) {
            return 0.0;
        }
        return this.totalGradePoints / this.totalCourses;
    }

    public static int size() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'size'");
    }
}