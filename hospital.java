
class Staff {
    int id;
    String name;
    double salary;

    Staff(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    double calculatePay() {
        return salary;
    }
}

class Doctor extends Staff {
    double fee;
    int patients;

    Doctor(int id, String n, double s, double fee, int p) {
        super(id, n, s);
        this.fee = fee;
        patients = p;
    }

    double calculatePay() {
        return salary + fee * patients;
    }
}

class Nurse extends Staff {
    String shift;

    Nurse(int id, String n, double s, String shift) {
        super(id, n, s);
        this.shift = shift;
    }

    double calculatePay() {
        if (shift.equalsIgnoreCase("Night"))
            return salary + 2000;
        return salary;
    }
}

class Technician extends Staff {
    int certifications;

    Technician(int id, String n, double s, int c) {
        super(id, n, s);
        certifications = c;
    }

    double calculatePay() {
        return salary + certifications * 500;
    }
}

public class Main {
    public static void main(String[] args) {
        Staff[] staff = {
            new Doctor(1, "Arun", 30000, 500, 10),
            new Nurse(2, "Bala", 20000, "Night"),
            new Technician(3, "Kumar", 25000, 3)
        };

        for (Staff s : staff) {
            System.out.println(s.name + " Salary: " +
                               s.calculatePay());
        }
    }
}
