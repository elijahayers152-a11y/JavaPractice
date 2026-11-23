package Assignment_8.student;

import java.util.Scanner;

public class StudentMain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("This program computes the GPA of each student.");
        System.out.println("For each student, enter the level (S = student, G = graduate, D = doctoral),");
        System.out.println("the name (one word), and the grade points of each course");
        System.out.println("(4.0 = A , 3.0 = B , 2.0 = C , 1.0 = D , 0.0 = F).");
        System.out.println("A graduate student also has a thesis topic, and a doctoral studentalso has an advisor");
        System.out.println();

        System.out.print("How many students?");
        int numStudents = scanner.nextInt();
        System.out.println();

        Student[] students = new Student[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.print("Level (S/G/D): ");
            String level = scanner.next().toUpperCase();

            System.out.print("Student name: ");
            String name = scanner.next();

            if (level.equals("S")) {
                students[i] = new Student(name);
            } else if (level.equals("G")) {
                System.out.print("Thesis topic (one word): ");
                String topic = scanner.next();
                students[i] = new GraduateStudent(name, topic);
            } else if (level.equals("D")) {
                System.out.print("Thesis topic (one word): ");
                String topic = scanner.next();
                System.out.print("Advisor (one word): ");
                String advisor = scanner.next();
                students[i] = new DoctoralStudent(name, topic, advisor);
            }

            System.out.print("How many courses? ");
            int courses = scanner.nextInt();

            for (int c = 1; c <= courses; c++) {
                System.out.print("Grade points for course " + c + ": ");
                double grade = scanner.nextDouble();
                students[i].addCourse(grade);
            }
            System.out.println();
        }

        System.out.printf("%-12s %-12s %-8s %-8s %-20s%n", "Name", "Level", "GPA", "Min", "Thesis Topic");
        for (Student s : students) {
            String topic = "";
            if (s instanceof GraduateStudent) {
                topic = ((GraduateStudent) s).getThesisTopic();
            }
            System.out.printf("%-12s %-12s %-8.2f %-8.2f %-20s%n", s.getName(), s.getLevel(), s.getGPA(), s.getMinGPA(), topic);
        }

        scanner.close();
    }
    
}
