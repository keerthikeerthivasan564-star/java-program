abstract class BankAccount {
    static final double MIN_BALANCE = 1000;
    final long accountNumber;
    double balance;

    BankAccount(long number, double balance) {
        this.accountNumber = number;
        this.balance = balance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        }
    }

    abstract void withdraw(double amount);

    void displayBalance() {
        System.out.println("Account: " + accountNumber);
        System.out.println("Balance: " + balance);
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(long number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && balance - amount >= MIN_BALANCE) {
            balance -= amount;
            System.out.println("Savings withdrawal successful");
        } else {
            System.out.println("Minimum balance required");
        }
    }
}

class CurrentAccount extends BankAccount {

    CurrentAccount(long number, double balance) {
        super(number, balance);
    }

    @Override
    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Current withdrawal successful");
        } else {
            System.out.println("Insufficient balance");
        }
    }
}

public class Main {
    public static void main(String[] args) {

        BankAccount a1 = new SavingsAccount(10001, 10000);
        BankAccount a2 = new CurrentAccount(10002, 5000);

        a1.deposit(2000);
        a1.withdraw(3000);
        a1.displayBalance();

        System.out.println();

        a2.deposit(1000);
        a2.withdraw(5500);
        a2.displayBalance();
    }
}
