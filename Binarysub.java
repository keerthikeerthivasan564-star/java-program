
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary: ");
        String a = sc.next();

        System.out.print("Enter second binary: ");
        String b = sc.next();

        int n = Math.max(a.length(), b.length());

        a = String.format("%" + n + "s", a).replace(' ', '0');
        b = String.format("%" + n + "s", b).replace(' ', '0');

        String comp = "";
        for (int i = 0; i < n; i++) {
            comp += (b.charAt(i) == '0') ? '1' : '0';
        }

        int carry = 1;
        String twos = "";

        for (int i = n - 1; i >= 0; i--) {
            int sum = (comp.charAt(i) - '0') + carry;
            twos = (sum % 2) + twos;
            carry = sum / 2;
        }

        String result = "";
        carry = 0;

        for (int i = n - 1; i >= 0; i--) {
            int sum = (a.charAt(i) - '0')
                    + (twos.charAt(i) - '0') + carry;

            result = (sum % 2) + result;
            carry = sum / 2;
        }

        if (carry == 1) {
            System.out.println("Difference = " + result);
        } else {
            System.out.println("Negative result (2's complement): " + result);
        }
    }
}
