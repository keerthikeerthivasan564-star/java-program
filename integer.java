
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter binary number: ");
        String binary = sc.next();

        int decimal = 0;

        for (int i = 0; i < binary.length(); i++) {
            int bit = binary.charAt(i) - '0';

            decimal = decimal * 2 + bit;
        }

        System.out.println("Decimal = " + decimal);
    }
}
