import java.util.Scanner;
class OctalToHexadecimal {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter an octal number: ");
         int octal = sc.nextInt();
        int decimal = 0;
        int base = 1;
        while (octal > 0) {
        int rem = octal % 10;
        decimal = decimal + rem * base;
        base = base * 8;
        octal = octal / 10;
        }
        String hex = Integer.toHexString(decimal);
        System.out.println("Hexadecimal: " + hex.toUpperCase());
    }
}
