package Assignment_7;

import java.util.Scanner;
import Lecture_8.Student;

public class StudentMain {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        System.out.print("How many students? ");
        int numStudents = console.nextInt();
        Student[] students = new Student[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.print("Student name: ");
            String name = console.next();

            Student s = new Student();

            System.out.print("How many courses? ");
            int numCourses = console.nextInt();

            for (int j = 1; j <= numCourses; j++) {
                System.out.print("Grade points for course " + j + ": ");
                double grade = console.nextDouble();
                s.addCourse(grade);
            }

            students[i] = s;
        }

        System.out.println("\n--- Results ---");
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
