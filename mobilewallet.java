
class MobileWallet {

    double balance = 200000;

    void transferFund(String mobileNumber, int amount) {

        if (balance >= amount) {

            balance = balance - amount;

            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Mobile Number: " + mobileNumber);
            System.out.println("Amount: " + amount);
            System.out.println("Balance: " + balance);
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    public static void main(String[] args) {

        MobileWallet obj = new MobileWallet();

        obj.transferFund("9876543210", 1000);
    }
}
