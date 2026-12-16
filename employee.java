class Employee {
    int id;
    String name;
    double salary;

    Employee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
    }
}

class Manager extends Employee {
    double bonus;
    int teamSize;

    Manager(int i, String n, double s,
            double b, int t) {
        super(i, n, s);
        bonus = b;
        teamSize = t;
    }

    void show() {
        display();
        System.out.println("Bonus: " + bonus);
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + (salary + bonus));
                           
    }
}

public class Main {
    public static void main(String[] args) {
        Manager m = new Manager(101, "Arun",
                                20000, 5000, 5);
        m.show();
    }
}