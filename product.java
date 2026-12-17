
class Product {
    int productId;
    String name;
    double price;

    static double tax;

    static {
        tax = 18.0;
        System.out.println("Inventory System Ready!");
    }

    Product(int productId, String name, double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    static double calculateFinalPrice(double price) {
        return price + (price * tax / 100);
    }

    void display() {
        System.out.println("Product: " + name);
        System.out.println("Price: " + price);
        System.out.println("Final Price: " +
            calculateFinalPrice(price));
    }
}

class Main {
    public static void main(String[] args) {

        Product p1 = new Product(101, "Laptop", 50000);
        Product p2 = new Product(102, "Mobile", 20000);

        System.out.println("Tax: " + Product.tax);

        p1.display();
        p2.display();

        Product.tax = 12.0;

        System.out.println("\nUpdated Tax: " + Product.tax);

        p1.display();
        p2.display();

        System.out.println("Price without object: " +
            Product.calculateFinalPrice(1000));
    }
}
