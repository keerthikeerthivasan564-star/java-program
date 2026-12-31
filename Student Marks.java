import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        int count = 0;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Enter mark: ");
            int mark = sc.nextInt();

            if (mark == -1)
                break;

            if (mark < 0 || mark > 100) {
                System.out.println("Invalid mark");
                continue;
            }

            sum += mark;
            count++;
        }

        if (count > 0)
            System.out.println("Average: " + (double) sum / count);
        else
            System.out.println("No valid marks");
    }
}