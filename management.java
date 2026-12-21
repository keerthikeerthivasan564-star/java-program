abstract class Employee {
    final int employeeId;
    String name;

    Employee(int id, String name) {
        this.employeeId = id;
        this.name = name;
    }

    abstract double calculateSalary();

    void displayDetails() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + calculateSalary());
    }
}

class TeachingStaff extends Employee {
    double basicSalary, allowance;

    TeachingStaff(int id, String name,
                  double salary, double allowance) {
        super(id, name);
        this.basicSalary = salary;
        this.allowance = allowance;
    }

    @Override
    double calculateSalary() {
        return basicSalary + allowance;
    }
}

class AdministrativeStaff extends Employee {
    double basicSalary, bonus;

    AdministrativeStaff(int id, String name,
                        double salary, double bonus) {
        super(id, name);
        this.basicSalary = salary;
        this.bonus = bonus;
    }

    @Override
    double calculateSalary() {
        return basicSalary + bonus;
    }
}

public class Main {
    public static void main(String[] args) {
        Employee e1 = new TeachingStaff(
            101, "Arun", 30000, 5000);

        Employee e2 = new AdministrativeStaff(
            102, "Kumar", 25000, 3000);

        e1.displayDetails();
        e2.displayDetails();
    }
}
