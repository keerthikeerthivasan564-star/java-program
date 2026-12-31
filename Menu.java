import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();

        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        int num = n;
        String result = "";

        switch (choice) {
            case 1:
                while (num > 0) {
                    result = (num % 2) + result;
                    num = num / 2;
                }
                System.out.println("Binary: " + result);
                break;

            case 2:
                while (num > 0) {
                    result = (num % 8) + result;
                    num = num / 8;
                }
                System.out.println("Octal: " + result);
                break;

            case 3:
                char[] hex = "0123456789ABCDEF".toCharArray();

                while (num > 0) {
                    result = hex[num % 16] + result;
                    num = num / 16;
                }
                System.out.println("Hexadecimal: " + result);
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}