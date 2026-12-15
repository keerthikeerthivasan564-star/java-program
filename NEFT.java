
class NEFT {

    double balance = 200000;

    void transferFund(long accountNumber, double amount) {

        double fee = 10;

        if (balance >= amount + fee) {

            balance = balance - amount - fee;

            System.out.println("NEFT Transfer Successful");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Transfer Amount: " + amount);
            System.out.println("Transaction Fee: " + fee);
            System.out.println("Balance: " + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    public static void main(String[] args) {

        NEFT obj = new NEFT();

        obj.transferFund(123456789L, 5000.0);
    }
}
