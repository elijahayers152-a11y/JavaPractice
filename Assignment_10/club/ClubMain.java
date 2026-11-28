package Assignment_10.club;

import java.util.*;

public class ClubMain {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        giveIntro();

        Club chess = new Club("Chess Club");
        Club robotics = new Club("Robotics Club");
        signUp(chess, new String[] {"Ana", "Ben", "Cy", "Dee", "Ana", "Eli", "Ben"});
        signUp(robotics, new String[] {"Dee", "Fay", "Ben", "Gus", "Cy", "Hal", "Fay"});
        System.out.println();
        System.out.println(chess);
        System.out.println(robotics);
        System.out.println();

        compareClubs(chess, robotics);
        lookupStudent(chess, robotics, console);
        collectDues(chess, robotics);

        console.close();
    }

    public static void giveIntro() {
        System.out.println("This program tracks the members of a club.");
        System.out.println("The members are stored in a TreeSet in alphabetical order.");
        System.out.println();
    }

    public static void signUp(Club club, String[] names) {
        for (String name : names) {
            if (!club.join(name)) {
                System.out.println(name + " already signed up for " + club.getName() + ".");
            }
        }
    }

    public static void compareClubs(Club first, Club second) {
        System.out.println("In both clubs: " + first.commonWith(second));
        Set<String> all = first.allWith(second);
        System.out.println("In at least one club: " + all);
        System.out.println("Only in " + first.getName() + ": " + first.onlyHere(second));
        System.out.println("Only in " + second.getName() + ": " + second.onlyHere(first));
        System.out.println(all.size() + " different student joined a club.");
        System.out.println();
    }

    public static void lookupStudent(Club first, Club second, Scanner console) {
        System.out.print("Look up which student? ");
        String name = console.next();
        if (first.isMember(name) && second.isMember(name)) {
            System.out.println(name + " is in " + first.getName() + " and " + second.getName() + ".");
        } else if (first.isMember(name)) {
            System.out.println(name + " is in " + first.getName() + ".");
        } else if (second.isMember(name)) {
            System.out.println(name + " is in " + second.getName() + ".");
        } else {
            System.out.println(name + " is in no club.");
        }
        System.out.println();
    }

    public static void collectDues(Club first, Club second) {
        Set<String> paid = new TreeSet<String>(Arrays.asList("Ana", "Cy", "Dee", "Fay", "Gus"));
        System.out.println("The students who paid the dues: " + paid);
        int removedFirst = first.removeUnpaid(paid);
        int removedSecond = second.removeUnpaid(paid);
        System.out.println(removedFirst + " members of " + first.getName() + " did not pay and were removed.");
        System.out.println(removedSecond + " members of " + second.getName() + " did not pay and were removed.");
        System.out.println(first);
        System.out.println(second);
    }
}
