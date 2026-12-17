
class Customer {

    String name;
    int cartProducts = 0;

    static int totalProducts = 0;

    Customer(String name) {
        this.name = name;
    }

    void addProduct(int count) {
        cartProducts += count;
        totalProducts += count;
    }

    void display() {
        System.out.println("Customer: " + name);
        System.out.println("Cart Products: " + cartProducts);
        System.out.println();
    }

    static void displayTotal() {
        System.out.println("Overall Products: " + totalProducts);
    }
}

class Main {
    public static void main(String[] args) {

        Customer c1 = new Customer("Arun");
        Customer c2 = new Customer("Bala");
        Customer c3 = new Customer("Kumar");

        c1.addProduct(3);
        c2.addProduct(5);
        c3.addProduct(2);

        c1.display();
        c2.display();
        c3.display();

        Customer.displayTotal();
    }
}
