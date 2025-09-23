package ua.opnu;


public class TimeSpan {

    private int hours;
    private int minutes;

    TimeSpan(int hours, int minutes) {
        if (hours < 0 || (minutes < 0 || minutes >= 60)) {
            this.hours = 0;
            this.minutes = 0;
            return;
        }
        this.hours = hours;
        this.minutes = minutes;
    }

    public int getHours() {
        return this.hours;
    }

    public int getMinutes() {
        return this.minutes;
    }

    void add(int addingHours, int addingMinutes) {
        if (addingHours < 0 || (addingMinutes < 0 || addingMinutes >= 60)) {
            return;
        }

        this.hours += addingHours;
        this.minutes += addingMinutes;

        if (this.minutes >= 60) {
            this.hours += this.minutes / 60;
            this.minutes = this.minutes % 60;
        }
    }

    void addTimeSpan(TimeSpan timespan) {
        int addingHours = timespan.getHours();
        int addingMinutes = timespan.getMinutes();

        if (addingHours < 0 || (addingMinutes < 0 || addingMinutes >= 60)) {
            return;
        }

        this.hours += addingHours;
        this.minutes += addingMinutes;

        if (this.minutes >= 60) {
            this.hours += this.minutes / 60;
            this.minutes = this.minutes % 60;
        }

    }

    double getTotalHours() {
        return this.hours + ((double) this.minutes / 60);
    }

    int getTotalMinutes() {
        return (this.hours * 60) + this.minutes;
    }

    void subtract(TimeSpan span) {
        // TODO: write method body
    }

    void scale(int factor) {
        // TODO: write method body
    }
}