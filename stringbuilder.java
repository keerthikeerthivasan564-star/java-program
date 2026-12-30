import java.uti.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter binary numbeer:");
        String s = sc.next();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '0') {
                result.append('1');
                else
                  result.append('0');
}
        int carry = 1;
        for (int i = result.length() -1; i >= 0; i--) {
            if (result.charAt(i) == '1' && carry == 1) {
                result.setcharAt(i, '0');
            } else if (carry == 1) {
                result.setCharAt(i, '1');
                carry = 0;
            }

        }
        System.out.println("2's Complement: " + result);
        sc.close();


        }
    }
}