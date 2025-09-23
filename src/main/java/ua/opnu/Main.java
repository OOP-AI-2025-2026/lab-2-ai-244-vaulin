package ua.opnu;

public class Main {
    public static void main(String[] args) {
        Student student1 = new Student("Name1", 2);

        student1.addCourse("Math");
        student1.addCourse("Coding");
        student1.addCourse("Physic");

        System.out.println(
                student1.getName()
                        + ": count of learning disciplines - "
                        + student1.getCourseCount()
        );
        System.out.println(
                student1.getName()
                        + ": year of studding - "
                        + student1.getYear()
        );
        System.out.println(
                student1.getName()
                        + ": paid off studding - "
                        + student1.getTuition()
        );
    }
}
