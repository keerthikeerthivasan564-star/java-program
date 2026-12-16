
class Vehicle {
    String regNo, brand;
    double rent;

    Vehicle() {
        System.out.println("Vehicle Default Constructor");
    }

    Vehicle(String r, String b, double rent) {
        this.regNo = r;
        this.brand = b;
        this.rent = rent;
        System.out.println("Vehicle Constructor");
    }

    Vehicle(Vehicle v) {
        this(v.regNo, v.brand, v.rent);
        System.out.println("Vehicle Copy Constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car(String r, String b, double rent, int seats, boolean ac) {
        super(r, b, rent);
        this.seats = seats;
        this.ac = ac;
        System.out.println("Car Constructor");
    }

    double calculateRent(int days) {
        double total = rent * days;
        if (ac) {
            total += total * 0.10;
        }
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        Car c = new Car("TN45AB1234", "BMW", 2000, 5, true);

        System.out.println("Rent: " + c.calculateRent(3));

        // Parent constructor runs first because
        // Java must initialize Vehicle before Car.
    }
}
