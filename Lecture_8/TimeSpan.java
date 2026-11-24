package Lecture_8;

public class TimeSpan {
    private int hours;
    private int minutes;

    public TimeSpan(int hours, int minutes) {
        this.hours = 0;
        this.minutes = 0;
        add(hours, minutes);
    }

    public void add(int hours, int minutes) {
        this.hours += hours + (minutes / 60);
        this.minutes += minutes % 60;
    }
}
