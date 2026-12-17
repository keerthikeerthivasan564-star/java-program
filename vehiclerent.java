
class Vehicle {
    String registrationNumber;
    String type;

    static int vehicleCount;

    static {
        vehicleCount = 0;
        System.out.println("Vehicle System Ready!");
    }

    Vehicle(String registrationNumber, String type) {
        this.registrationNumber = registrationNumber;
        this.type = type;
        vehicleCount++;
    }

    static boolean compareCategory(String type1, String type2) {
        return type1.equalsIgnoreCase(type2);
    }

    void display() {
        System.out.println(registrationNumber + " - " + type);
    }
}

class Main {
    public static void main(String[] args) {

        Vehicle v1 = new Vehicle("TN45AB1234", "Car");
        Vehicle v2 = new Vehicle("TN45CD5678", "Bike");
        Vehicle v3 = new Vehicle("TN45EF9012", "Car");

        v1.display();
        v2.display();
        v3.display();

        System.out.println("Total Vehicles: " +
            Vehicle.vehicleCount);

        System.out.println("Same Category: " +
            Vehicle.compareCategory(v1.type, v3.type));
    }
}
