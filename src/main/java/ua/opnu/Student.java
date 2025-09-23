package ua.opnu;

import java.util.*;

public class Student {
    private String studentName;
    private int yearOfStudding;

    private List<String> discipline = new ArrayList<String>();

    private int moneyPaidOffStudding;

    public Student(String studentName, int yearOfStudding) {
        if (!(yearOfStudding >= 0 && yearOfStudding < 4)) {
            throw new IllegalArgumentException(
                    "Year must be in range '0 < year <= 4'"
            );
        } else if (studentName.isEmpty()) {
            throw new IllegalArgumentException(
                    "Invalid student name"
            );
        }

        this.studentName = studentName;
        this.yearOfStudding = yearOfStudding;
    }

    public void addCourse(String courseName) {
        if (courseName instanceof String && !(courseName.isEmpty())) {
            this.discipline.add(courseName);
        }
    }

    public int getTuition() {
        int MONEY_FOR_ONE_YEAR_STUDDING = 20000;

        this.moneyPaidOffStudding = MONEY_FOR_ONE_YEAR_STUDDING * this.yearOfStudding;
        return this.moneyPaidOffStudding;
    }

    public void dropAll() {
        this.discipline.clear();
    }

    public int getCourseCount() {
        return discipline.size();
    }

    public String getName() {
        return this.studentName;
    }

    public int getYear() {
        return this.yearOfStudding;
    }
}
