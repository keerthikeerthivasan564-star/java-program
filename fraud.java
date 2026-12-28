public class Main {
    public static void main(String[] args) {

        int amount = 75000;
        boolean differentLocation = true;
        int transactionsPerMinute = 5;

        if ((amount > 50000 && differentLocation) ||
             transactionsPerMinute > 3) {

            System.out.println("FRAUD ALERT!");
            System.out.println("Transaction Blocked");

        } else {

            System.out.println("Transaction Approved");

        }
    }
}