public class Main {
    public static void main(String[] args) {

        int balance = 10000;
        int withdraw = 3000;

        if (withdraw > 0 && withdraw <= balance) {
            balance = balance - withdraw;
            System.out.println("Transaction Successful");
            System.out.println("Remaining Balance: " + balance);
        } else {
            System.out.println("Transaction Failed");
        }
    }
}