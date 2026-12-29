
import java.util.Scanner;

class OctalToHexadecimal {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter octal number: ");
        int octal = sc.nextInt();

        int decimal = 0;
        int base = 1;

        while (octal > 0) {

            int rem = octal % 10;

            if (rem > 7) {
                System.out.println("Invalid octal number");
                return;
            }

            decimal = decimal + rem * base;

            base = base * 8;

            octal = octal / 10;
        }

        String hex = "";

        while (decimal > 0) {

            int rem = decimal % 16;

            if (rem < 10) {
                hex = rem + hex;
            } else {
                hex = (char)(rem - 10 + 'A') + hex;
            }

            decimal = decimal / 16;
        }

        System.out.println("Hexadecimal: " + hex);
    }
}
