public class Main {
    public static void main(String[] args) {

        int balance = 10000;
        int withdrawal = 3750;

        int remaining = balance - withdrawal;

        int notes = withdrawal / 500;

        int extra = withdrawal % 500;

        System.out.println("Original Balance: " + balance);
        System.out.println("Withdrawal: " + withdrawal);
        System.out.println("Remaining Balance: " + remaining);
        System.out.println("500 Notes: " + notes);
        System.out.println("Extra Amount: " + extra);
    }
}