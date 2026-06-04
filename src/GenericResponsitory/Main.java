package GenericResponsitory;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        Responsitory<Student> students = new Responsitory<>();

        students.add(new Student("fanny"));
        students.add(new Student("eric"));

        students.displayAll();

        System.out.println("Total students: " + students.count());
    }
}

