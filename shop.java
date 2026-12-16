
class Product {
    int id;
    String name;
    double price;

    Product(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    double finalPrice() {
        return price;
    }
}

class ElectronicProduct extends Product {
    int warranty;
    String brand;

    ElectronicProduct(int id, String name, double price,
                      int warranty, String brand) {
        super(id, name, price);
        this.warranty = warranty;
        this.brand = brand;
    }

    double finalPrice() {
        // Adds 18% GST to original product price.
        return super.finalPrice() * 1.18;
    }
}

class Smartphone extends ElectronicProduct {
    int ram, storage, battery;
    double discount = 2000;

    Smartphone(int id, String name, double price,
               int warranty, String brand,
               int ram, int storage, int battery) {
        super(id, name, price, warranty, brand);
        this.ram = ram;
        this.storage = storage;
        this.battery = battery;
    }

    double finalPrice() {
        // Product gives original price.
        // ElectronicProduct adds GST.
        // Smartphone subtracts exchange discount.
        return super.finalPrice() - discount;
    }
}

public class Main {
    public static void main(String[] args) {
        Smartphone s = new Smartphone(
            101, "iPhone", 50000, 2, "Apple", 8, 256, 4500);

        System.out.println("Final Price: " + s.finalPrice());
    }
}
