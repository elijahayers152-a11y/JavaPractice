package Lab_9;

public class PolyMain {
    public static void main(String[] args) {
        Vehicle[] fleet = {new Vehicle(), new Vehicle()};
        for (int i = 0; i < fleet.length; i++) {
            fleet[i].describe();
            if ("Car".equals(fleet[i].getClass().getSimpleName())) {
                try {
                    java.lang.reflect.Method honk = fleet[i].getClass().getMethod("honk");
                    honk.invoke(fleet[i]);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
        Vehicle c = new Vehicle();
        c.describe();
    }
}
