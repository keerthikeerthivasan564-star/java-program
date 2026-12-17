
class BankAccount {
    int accountNumber;
    double balance;

    static double interestRate = 6.0;

    BankAccount(int acc, double bal) {
        accountNumber = acc;
        balance = bal;
    }

    void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: " + balance);
        System.out.println("Interest Rate: " + interestRate + "%");
        System.out.println();
    }

    static void changeInterestRate(double rate) {
        interestRate = rate;
    }

    static void calculateInterest(BankAccount acc) {
        double interest = acc.balance * interestRate / 100;

        System.out.println("Account Number: " + acc.accountNumber);
        System.out.println("Interest: " + interest);
    }
}

class Main {
    public static void main(String[] args) {

        BankAccount a1 = new BankAccount(1001, 50000);
        BankAccount a2 = new BankAccount(1002, 80000);

        System.out.println("Initial Interest Rate: 6%");

        a1.display();
        a2.display();

        BankAccount.changeInterestRate(8.0);

        System.out.println("After Interest Rate Change:");

        a1.display();
        a2.display();

        BankAccount a3 = new BankAccount(1003, 100000);

        a3.display();

        System.out.println("Interest Calculation:");

        BankAccount.calculateInterest(a1);
        BankAccount.calculateInterest(a2);
        BankAccount.calculateInterest(a3);
    }
}
