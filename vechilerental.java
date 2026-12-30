
abstract class Vehicle {
    final String registrationNumber;
    double rentalRate;

    Vehicle(String number, double rate) {
        registrationNumber = number;
        rentalRate = rate;
    }

    abstract double calculateRental(int days);

    void display() {
        System.out.println("Registration: " + registrationNumber);
    }
}

class Car extends Vehicle {

    Car(String number, double rate) {
        super(number, rate);
    }

    @Override
    double calculateRental(int days) {
        return rentalRate * days + 500;
    }
}

class Bike extends Vehicle {

    Bike(String number, double rate) {
        super(number, rate);
    }

    @Override
    double calculateRental(int days) {
        return rentalRate * days + 100;
    }
}

public class Main {
    public static void main(String[] args) {

        Vehicle v1 = new Car("TN45AB1234", 2000);
        Vehicle v2 = new Bike("TN45CD5678", 500);

        v1.display();
        System.out.println("Car Rental: " +
            v1.calculateRental(3));

        v2.display();
        System.out.println("Bike Rental: " +
            v2.calculateRental(3));
    }
}
