package ua.opnu;


public class TimeSpan {
    private final int ONE_HOUR_IN_MINUTES = 60;

    private int hours;
    private int minutes;

    public TimeSpan(int hours, int minutes) {
        if (hours < 0 || (minutes < 0 || minutes >= ONE_HOUR_IN_MINUTES)) {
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

    public void add(int addingHours, int addingMinutes) {
        if (addingHours < 0 || (addingMinutes < 0 || addingMinutes >= ONE_HOUR_IN_MINUTES)) {
            return;
        }

        this.hours += addingHours;
        this.minutes += addingMinutes;

        if (this.minutes >= ONE_HOUR_IN_MINUTES) {
            this.hours += this.minutes / ONE_HOUR_IN_MINUTES;
            this.minutes = this.minutes % ONE_HOUR_IN_MINUTES;
        }
    }

    public void addTimeSpan(TimeSpan timespan) {
        int ExternalAddingHours = timespan.getHours();
        int ExternalAddingMinutes = timespan.getMinutes();

        this.add(ExternalAddingHours, ExternalAddingMinutes);
    }

    public double getTotalHours() {
        return this.hours + ((double) this.minutes / ONE_HOUR_IN_MINUTES);
    }

    public int getTotalMinutes() {
        return (this.hours * ONE_HOUR_IN_MINUTES) + this.minutes;
    }

    public void subtract(TimeSpan span) {
        int externalHours = span.getHours();
        int externalMinutes = span.getMinutes();

        if (span.getTotalMinutes() > this.getTotalMinutes()) {
            return;
        }

        this.hours -= externalHours;
        this.minutes -= externalMinutes;

        if (this.minutes < 0) {
            this.hours--;
            this.minutes = ONE_HOUR_IN_MINUTES + this.minutes;
        }
    }

    public void scale(int factor) {
        if (factor <= 0) {
            return;
        }

        int refactor = this.getTotalMinutes() * factor;

        int newHours = refactor / ONE_HOUR_IN_MINUTES;
        int newMinutes = refactor - (newHours * ONE_HOUR_IN_MINUTES);

        this.hours = newHours;
        this.minutes = newMinutes;
    }
}