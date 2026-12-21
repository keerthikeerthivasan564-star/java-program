abstract class Patient {
    final int patientId;
    String name;

    Patient(int id, String name) {
        patientId = id;
        this.name = name;
    }

    abstract double calculateCharge();

    void displayRecord() {
        System.out.println("Patient ID: " + patientId);
        System.out.println("Name: " + name);
        System.out.println("Treatment Charge: " +
            calculateCharge());
    } 
}

class Inpatient extends Patient {
    int days;
    double dailyCharge;

    Inpatient(int id, String name, int days, double charge) {
        super(id, name);
        this.days = days;
        dailyCharge = charge;
    }

    @Override
    double calculateCharge() {
        return days * dailyCharge;
    }
}

class Outpatient extends Patient {
    double consultationFee;
    double medicineCharge;

    Outpatient(int id, String name, double fee, double medicine) {
        super(id, name);
        consultationFee = fee;
        medicineCharge = medicine;
    }

    @Override
    double calculateCharge() {
        return consultationFee + medicineCharge;
    }
}

public class Main {
    public static void main(String[] args) {
        Patient p1 = new Inpatient(201, "keerthi",  2000);
        Patient p2 = new Outpatient(202, "Mani", 50, 1000);

        p1.displayRecord();
        p2.displayRecord();
    }
}
