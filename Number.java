import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int n = sc.nextInt();

        System.out.println("1. Positive or Negative");
        System.out.println("2. Even or Odd");
        System.out.println("3. Divisible by 5");
        System.out.println("4. Palindrome");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                if (n > 0)
                    System.out.println("Positive");
                else if (n < 0)
                    System.out.println("Negative");
                else
                    System.out.println("Zero");
                break;

            case 2:
                if (n % 2 == 0)
                    System.out.println("Even");
                else
                    System.out.println("Odd");
                break;

            case 3:
                if (n % 5 == 0)
                    System.out.println("Divisible by 5");
                else
                    System.out.println("Not divisible by 5");
                break;

            case 4:
                int original = n;
                int rev = 0;

                while (n > 0) {
                    rev = rev * 10 + n % 10;
                    n = n / 10;
                }

                if (original == rev)
                    System.out.println("Palindrome");
                else
                    System.out.println("Not Palindrome");
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}