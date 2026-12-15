import java.util.Scanner;
class Power {
Power() {

Scanner sc = new Scanner(System.in);

System.out.print("Enter the value of x: ");
int x = sc.nextInt();
System.out.print("Enter the value of n: ");
int n = sc.nextInt();
for (int i = 1; i <= n; i++) {
int result = 1;
for (int j = 1; j <= i; j++) {
result = result * x;
}

System.out.println(x + "^" + i + " = " + result);
}
}

public static void main(String[] args) {
Power p = new Power();
}
}
