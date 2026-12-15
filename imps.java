
class IMPS {

    double balance = 200000;

    void transferFund(long accountNumber,
                      double amount,
                      boolean isImmediate) {

        if (isImmediate) {

            double fee = 5;
            double gst = fee * 18 / 100;
            double totalFee = fee + gst;

            if (balance >= amount + totalFee) {

                balance = balance - amount - totalFee;

                System.out.println("IMPS Transfer Successful");
                System.out.println("Account Number: " + accountNumber);
                System.out.println("Amount: " + amount);
                System.out.println("Fee: " + fee);
                System.out.println("GST: " + gst);
                System.out.println("Balance: " + balance);
            }
            else {
                System.out.println("Insufficient Balance");
            }
        }
        else {

            System.out.println("NEFT Transfer Selected");

            transferFund(accountNumber, amount);
        }
    }

    
    void transferFund(long accountNumber, double amount) {

        double fee = 10;

        if (balance >= amount + fee) {

            balance = balance - amount - fee;

            System.out.println("NEFT Transfer Successful");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Amount: " + amount);
            System.out.println("Fee: " + fee);
            System.out.println("Balance: " + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    public static void main(String[] args) {

        IMPS obj = new IMPS();

        obj.transferFund(123456789L, 3000.0, true);
    }
}
