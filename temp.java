
class GradeProcessor {

    static void calculate(int m1, int m2, int m3) {

        double w1 = 0.3;
        double w2 = 0.3;
        double w3 = 0.4;

        double average =
            (m1 * w1) + (m2 * w2) + (m3 * w3);

        String grade =
            average >= 90 ? "A" :
            average >= 75 ? "B" :
            average >= 60 ? "C" : "F";

        boolean pass =
            (average >= 40) &&
            ((m1 >= 35 && m2 >= 35) ||
             (m1 >= 35 && m3 >= 35) ||
             (m2 >= 35 && m3 >= 35));

        System.out.println("Marks: " +
            m1 + ", " + m2 + ", " + m3);

        System.out.println("Average: " + average);
        System.out.println("Grade: " + grade);
        System.out.println("Result: " +
            (pass ? "PASS" : "FAIL"));

        System.out.println("-------------------");
    }

    public static void main(String[] args) {

        calculate(95, 90, 95);
        calculate(80, 75, 70);
        calculate(50, 40, 30);
        calculate(100, 20, 20);
    }
}
