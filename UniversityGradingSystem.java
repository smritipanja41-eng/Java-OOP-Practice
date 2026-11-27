import java.util.Scanner;

abstract class Person {
    protected String name;
    protected int id;

    Person(String name, int id) {
        this.name = name;
        this.id = id;
    }

    abstract void displayResult();
}

abstract class Student extends Person {
    protected int semester;

    Student(String name, int id, int semester) {
        super(name, id);
        this.semester = semester;
    }

    abstract String calculateGrade();
}

class ExamResult extends Student {
    private double marks;

    ExamResult(String name, int id, int semester, double marks) {
        super(name, id, semester);
        this.marks = marks;
    }

    @Override
    String calculateGrade() {
        if (marks >= 90) return "O (Outstanding)";
        if (marks >= 80) return "A+ (Excellent)";
        if (marks >= 70) return "A (Very Good)";
        if (marks >= 60) return "B (Good)";
        if (marks >= 40) return "P (Pass)";
        return "F (Fail)";
    }

    @Override
    void displayResult() {
        System.out.println("\n--- University Examination Report ---");
        System.out.println("Student Name : " + name);
        System.out.println("Student ID   : " + id);
        System.out.println("Semester     : " + semester);
        System.out.println("Marks Scored : " + marks);
        System.out.println("Final Grade  : " + calculateGrade());
    }
}

public class UniversityGradingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        System.out.print("Enter Semester: ");
        int sem = sc.nextInt();
        System.out.print("Enter Marks (out of 100): ");
        double marks = sc.nextDouble();

        ExamResult result = new ExamResult(name, id, sem, marks);
        result.displayResult();
        sc.close();
    }
}
