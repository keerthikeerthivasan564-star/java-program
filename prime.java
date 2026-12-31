import java.util.Scanner;
class Main{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    System.out.print("Enter starting limit:");
    int end = sc.nextInt();
    int count = 0;
     for (int n = start; n <= end; n++) {
        if (n < 2) {
            continue;
        boolean prime = true;
        for (int i = 2; i <= n /i; i++) {
            if (n % i == 0) {
                prime = false;
                break;
            }
        }
        if (!prime) {
            continue;
        
        System.out.print(n);
        count++;
        if (count == 10) {
            break;
        }
        }
        }
        

        

        
     