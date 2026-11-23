package Assignment_8.student;

public class Student {
    private String name;
    private double totalGradePoints;
    private int courseCount;

    public Student(String name) {
        this.name = name;
        this.totalGradePoints = 0.0;
        this.courseCount = 0;
    }

    public void addCourse(double gradePoints) {
        this.totalGradePoints += gradePoints;
        this.courseCount++;
    }

    public String getName() {
        return name;
    }

    public double getGPA() {
        if (courseCount == 0) {
            return 0.0;
        }
        return totalGradePoints / courseCount;
    }

    public String getLevel(){
        return "Student";
    }

    public double getMinGPA(){
        return 2.0;
    }

    public boolean isGoodStanding() {
        return getGPA() >= getMinGPA();
    }

    @Override 
    public String toString() {
        return "Student[name=" + name + ", gpa=" + String.format("%.2f", getGPA()) + "]";
    }
}

    
