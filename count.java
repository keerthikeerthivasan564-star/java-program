import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter decimal number: ");
        int n = sc.nextInt();
        String binary = "";
        int num = n;
        if (num == 0)
            binary = "0";
        while (num > 0) {
            binary = (num % 2) + binary;
            num = num / 2;
        }
        int count = 0;
        int max = 0;
        for (int i = 0; i < binary.length(); i++) {
              if (binary.charAt(i) == '1') {
                count++;
              if (count > max)
                    max = count;

            } else {
                count = 0;
            }
        }

        System.out.println("Binary = " + binary);
        System.out.println("Maximum consecutive 1s = " + max);
    }
}
