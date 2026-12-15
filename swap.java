
class BitTricks {

    public static void main(String[] args) {

        // a) Swap using XOR
        int a = 10;
        int b = 20;

        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("After Swap:");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        // b) Power of Two
        int n = 16;

        boolean power = n > 0 && (n & (n - 1)) == 0;

        System.out.println("Power of Two: " + power);

        // c) Count Set Bits
        int num = 15;
        int count = 0;

        while (num != 0) {
            count += num & 1;
            num >>>= 1;
        }

        System.out.println("Set Bits: " + count);

        // d) Odd or Even
        int value = 7;

        System.out.println("Is Odd: " +
            ((value & 1) != 0));

        // e) Multiply by 8 and Divide by 4
        int x = 20;

        System.out.println("Multiply by 8: " + (x << 3));
        System.out.println("Divide by 4: " + (x >> 2));

        // Difference between >> and >>>
        int negative = -8;

        System.out.println("Right Shift: " + (negative >> 1));
        System.out.println("Unsigned Shift: " + (negative >>> 1));
    }
}
