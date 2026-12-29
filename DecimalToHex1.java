import java.util.Scanner;
public class DecimalToHex {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a decimal number: ");
        int num = sc.nextInt();
        String hex = Integer.toHexString(num);
        System.out.println("Hexadecimal: " + hex.toUppercase());
        sc.close();
    }
}