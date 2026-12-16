
class Person {
    String name;
    int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }
}

class Student extends Person {
    int roll;
    String dept;

    Student(String name, int age, int roll, String dept) {
        super(name, age);
        this.roll = roll;
        this.dept = dept;
    }

    void display() {
        super.display();
        System.out.println("Roll: " + roll);
        System.out.println("Department: " + dept);
    }
}

class GraduateStudent extends Student {
    double cgpa;
    String thesis;

    GraduateStudent(String n, int a, int r, String d,
                    double cgpa, String thesis) {
        super(n, a, r, d);
        this.cgpa = cgpa;
        this.thesis = thesis;
    }

    String result() {
        if (cgpa >= 8.5)
            return "Distinction";
        else if (cgpa >= 7)
            return "First Class";
        else
            return "Pass";
    }

    void display() {
        super.display();
        System.out.println("CGPA: " + cgpa);
        System.out.println("Thesis: " + thesis);
        System.out.println("Result: " + result());
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        GraduateStudent s1 = new GraduateStudent(
            "Arun", 21, 101, "Cybersecurity", 9.0, "AI Security");

        GraduateStudent s2 = new GraduateStudent(
            "Bala", 22, 102, "CSE", 7.5, "Cloud Computing");

        GraduateStudent s3 = new GraduateStudent(
            "Kumar", 21, 103, "IT", 6.5, "Networking");

        s1.display();
        s2.display();
        s3.display();
    }
}
