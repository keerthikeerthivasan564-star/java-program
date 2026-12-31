class Main {
    public static void main(String[] args) {

        for (int i = 100; i <= 999; i++) {

            if (i % 7 != 0 || i % 11 != 0)
                continue;

            System.out.println("Number: " + i);
            break;
        }
    }
}