package Lab_9;

public class Employee {
    public double getSalary() {
        return 40000.0;
    }

    public String getVacationForm() {
        return "yellow";
    }
}

class Lawyer extends Employee {
    public String getVacationForm(String color) {
        return "pink";
    }

    public double getSalary(){
        return 50000.0;
    }
}
