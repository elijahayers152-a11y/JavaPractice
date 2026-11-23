package Assignment_8.student;

public class DoctoralStudent extends GraduateStudent {
    private String advisor;

    public DoctoralStudent(String name, String thesisTopic, String advisor) {
        super(name, thesisTopic);
        this.advisor = advisor;
    }

    public String getAdvisor() {
        return advisor;
    }

    @Override 
    public String getLevel() {
        return "Doctoral";
    }

    @Override 
    public double getMinGPA() {
        return 3.5;
    }

    @Override 
    public String toString() {
        return super.toString() + ", advisor=" + advisor;
    }
}