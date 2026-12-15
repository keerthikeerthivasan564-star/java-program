
class TypePromotion {

    static void show(Object obj) {
        System.out.println("Type: " +
            obj.getClass().getSimpleName());
    }

    public static void main(String[] args) {

        // 1. Byte + Byte = Int
        byte a = 10;
        byte b = 20;

        Object result1 = a + b;

        System.out.println("Byte + Byte = " + result1);
        show(result1);

        // 2. Char + Int = Int
        char ch = 'A';
        int num = 10;

        Object result2 = ch + num;

        System.out.println("Char + Int = " + result2);
        show(result2);

        // 3. Compound assignment
        int x = 10;

        x *= 2.5;

        System.out.println("Compound Assignment: " + x);
        show(x);

        // 4. Integer division
        int p = 10;
        int q = 3;

        Object result3 = p / q;
        Object result4 = (double) p / q;

        System.out.println("Integer Division: " + result3);
        show(result3);

        System.out.println("Floating Division: " + result4);
        show(result4);

        // 5. Int to Float precision loss
        int big = 16777217;

        float f = big;

        System.out.println("Original Int: " + big);
        System.out.println("Converted Float: " + f);
        show(f);
    }
}
