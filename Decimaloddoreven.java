
import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        int num = n;
        String binary = "";
        int count = 0;

        if (num == 0)
            binary = "0";

        while (num > 0) {
            int rem = num % 2;

            binary = rem + binary;

            if (rem == 1)
                count++;

            num = num / 2;
        }

        System.out.println("Binary = " + binary);
        System.out.println("Number of 1s = " + count);

        if (count % 2 == 0)
            System.out.println("Even number of 1s");
        else
            System.out.println("Odd number of 1s");
    }
}
