import java.util.Scanner;
Class Manin {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter fisrt binary:");
        String a = sc.next();
        System.out.print("Enter second binary:");
        String b = sc.next();
        int i = a.length() -1;
        int j = b.length() -1;
        int carry = 0;
        String result = "";
        while (i >=0 || j >= 0 || carry == 1) {
            int sum = carry;
            if (i >= 0) {
                sum += a.charAt(i) - '0';
                i--;
            }
            if (j >= 0) {
                sum += b.charAt(j) - '0';
                j--;
            }
            result = (sum % 2) + result;
            carry = sum / 2;
        }
        System.out.println("Sum: " + result);
    }
    
}