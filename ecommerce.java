
abstract class Payment {
    final String transactionId;
    double amount;

    Payment(String id, double amount) {
        transactionId = id;
        this.amount = amount;
    }

    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction Valid");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    abstract void processPayment();
}

class CreditCard extends Payment {
    CreditCard(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Credit Card Payment: " + amount);
    }
}

class UPI extends Payment {
    UPI(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("UPI Payment: " + amount);
    }
}

class NetBanking extends Payment {
    NetBanking(String id, double amount) {
        super(id, amount);
    }

    @Override
    void processPayment() {
        System.out.println("Net Banking Payment: " + amount);
    }
}

public class Main {
    public static void main(String[] args) {

        Payment p1 = new CreditCard("TX101", 5000);
        Payment p2 = new UPI("TX102", 2000);
        Payment p3 = new NetBanking("TX103", 3000);

        p1.validateTransaction();
        p1.processPayment();

        p2.validateTransaction();
        p2.processPayment();

        p3.validateTransaction();
        p3.processPayment();
    }
}
