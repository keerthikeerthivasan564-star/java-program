
abstract class Employee {
    final String policyCode;
    String name;
    int presentDays;
    int absentDays;
    double dailySalary;

    Employee(String code, String name,
             int present, int absent, double salary) {
        policyCode = code;
        this.name = name;
        presentDays = present;
        absentDays = absent;
        dailySalary = salary;
    }

    void recordAttendance() {
        System.out.println("Attendance recorded for " + name);
        System.out.println("Present: " + presentDays);
        System.out.println("Absent: " + absentDays);
    }

    abstract double calculateDeduction();

    void generateReport() {
        System.out.println("Policy: " + policyCode);
        System.out.println("Employee: " + name);
        System.out.println("Deduction: " + calculateDeduction());
    }
}

class PermanentEmployee extends Employee {
    PermanentEmployee(String code, String name,
                      int present, int absent, double salary) {
        super(code, name, present, absent, salary);
    }

    @Override
    double calculateDeduction() {
        return absentDays * dailySalary;
    }
}

class ContractEmployee extends Employee {
    ContractEmployee(String code, String name,
                     int present, int absent, double salary) {
        super(code, name, present, absent, salary);
    }

    @Override
    double calculateDeduction() {
        return absentDays * dailySalary * 1.5;
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e1 = new PermanentEmployee(
            "POL01", "Arun", 25, 5, 1000);

        Employee e2 = new ContractEmployee(
            "POL02", "Kumar", 25, 5, 1000);

        e1.recordAttendance();
        e1.generateReport();

        System.out.println();

        e2.recordAttendance();
        e2.generateReport();
    }
}

            
        
    