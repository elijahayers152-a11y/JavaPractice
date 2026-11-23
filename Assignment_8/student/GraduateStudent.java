package Assignment_8.student;

public class GraduateStudent extends Student {
    public static final String LEVEL = null;
    private String thesisTopic;

    public GraduateStudent(String name, String thesisTopic) {
        super(name);
        this.thesisTopic = thesisTopic;
    }

    public String getThesisTopic() {
        return thesisTopic;
    }

    @Override 
    public String getLevel() {
        return "Graduate";
    }

    @Override 
    public double getMinGPA() {
        return 3.0;
    }

    @Override 
    public String toString() {
        return super.toString() + ", thesisTopic=" + thesisTopic;
    }
}
