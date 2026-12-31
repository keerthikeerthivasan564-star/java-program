import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter grade: ");
        char grade = sc.next().toUpperCase().charAt(0);

        switch (grade) {
            case 'A':
                System.out.println("Excellent");
                System.out.println("Outstanding performance");
                break;

            case 'B':
                System.out.println("Very Good");
                System.out.println("Keep improving");
                break;

            case 'C':
                System.out.println("Good");
                System.out.println("Satisfactory performance");
                break;

            case 'D':
                System.out.println("Average");
                System.out.println("Work harder");
                break;

            case 'F':
                System.out.println("Fail");
                System.out.println("Need improvement");
                break;

            default:
                System.out.println("Invalid grade");
        }
    }
}