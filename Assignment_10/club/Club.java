package Assignment_10.club;

import java.util.*;

public class Club {
    private String name;
    private Set<String> members;

    public Club(String name) {
        this.name = name;
        this.members = new TreeSet<String>();
    }

    public String getName() {
        return name;
    }

    public boolean join(String student) {
        return members.add(student);
    }

    public boolean isMember(String student) {
        return members.contains(student);
    }

    public int size() {
        return members.size();
    }

    public Set<String> commonWith(Club other) {
        Set<String> result = new TreeSet<String>(this.members);
        result.retainAll(other.members);
        return result;
    }

    public Set<String> allWith(Club other) {
        Set<String> result = new TreeSet<String>(this.members);
        result.removeAll(other.members);
        return result;
    }

    public Set<String> onlyHere(Club other) {
        Set<String> result = new TreeSet<String>(this.members);
        result.removeAll(other.members);
        return result;
    }

    public int removeUnpaid(Set<String> paid) {
        int removedCount = 0;
        Iterator<String> it = members.iterator();
        while (it.hasNext()) {
            String student = it.next();
            if (!paid.contains(student)) {
                it.remove();
                removedCount++;
            }
        }
        return removedCount;
    }

    public String toString() {
        return name + " (" + members.size() + " members): " + members;
    }
}
