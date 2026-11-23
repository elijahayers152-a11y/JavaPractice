package Assignment_8.student;

import java.util.*;

public class RosterMain {
    public static void main(String[] args) {
        giveIntro();

        Roster roster = buildRoster();
        System.out.println("The roster has " + roster.size() + " students.");
        System.out.println();

        roster.printReport();
        System.out.printf("Average GPA: %.2f%n", roster.averageGPA());
        System.out.println();

        System.out.println("Looking for Dan: " + roster.find("dan"));
        System.out.println("Looking for Zoe: " + roster.find("Zoe"));
        System.out.println();

        System.out.println("Bob leaves the university: removed = " + roster.removeByName("Bob"));
        System.out.println("Zoe leaves the university: removed = " + roster.removeByName("Zoe"));
        System.out.println();

        System.out.println("The graduate students:");

        ArrayList<Student> gradStudents = roster.getByLevel(GraduateStudent.LEVEL);
        printList(gradStudents);
        System.out.println();

        int removed = roster.removeNotInGoodStanding();
        System.out.println(removed + " students are not in good standing and were removed.");
        System.out.println();
        roster.printReport();
        System.out.printf("Average GPA: %.2f%n", roster.averageGPA());
    }

    private static Roster buildRoster() {
        return new Roster();
    }

    public static void giveIntro() {
        System.out.println("This program keeps a roster of students in an ArrayList.");
        System.out.println("The roster holds plain, graduate and doctoral students together.");
        System.out.println();
    }

    public static Student withGrades(Student student, double[] gradePoints) {
        for (double points : gradePoints) {
            student.addCourse(points);
        }
        return student;
    }

    public static void printList(ArrayList<Student> list) {

        if (list.isEmpty()) {
            System.out.println("   (none)");
        } else {
            for (Student s : list) {
                System.out.println("   " + s.getName() + " (" + s.getLevel() + ")");
            }
        }
    }
}