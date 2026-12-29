
import java.util.Scanner;

class OctalToBinary {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter octal number: ");
        int octal = sc.nextInt();

        String binary = "";

        while (octal > 0) {
            int rem = octal % 10;

            if (rem > 7) {
                System.out.println("Invalid octal number");
                return;
            }

            String value = "";

            switch (rem) {
                case 0: value = "000"; break;
                case 1: value = "001"; break;
                case 2: value = "010"; break;
                case 3: value = "011"; break;
                case 4: value = "100"; break;
                case 5: value = "101"; break;
                case 6: value = "110"; break;
                case 7: value = "111"; break;
            }

            binary = value + binary;

            octal = octal / 10;
        }

        binary = binary.replaceFirst("^0+(?!$)", "");

        System.out.println("Binary: " + binary);
    }
}
