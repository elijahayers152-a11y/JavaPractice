package Lecture_8;

public class Point {
    static int x;
    static int y;

    public void distanceFromOrigin() {
        Math.sqrt(x * x + y * y);
    }

    public static void translate(int dx, int dy) {
        x += dx;
        y += dy;
    }
}
