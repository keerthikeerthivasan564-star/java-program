
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first binary: ");
        String a = sc.next();

        System.out.print("Enter second binary: ");
        String b = sc.next();

        System.out.print("Enter fixed bit size: ");
        int n = sc.nextInt();

        int x = Integer.parseInt(a, 2);
        int y = Integer.parseInt(b, 2);

        int sum = x + y;

        int limit = 1 << n;

        System.out.println("Result = "
                + Integer.toBinaryString(sum));

        if (sum >= limit)
            System.out.println("Overflow occurred");
        else
            System.out.println("No overflow");
    }
}
