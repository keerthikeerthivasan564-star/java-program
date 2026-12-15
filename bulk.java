import java.util.Arrays;

public static double[] computeDailyBalances(
        double initialCapital, double[] factors) {

    double[] balances = Arrays.stream(factors)
            .map(f -> initialCapital * f)
            .toArray();

    Arrays.parallelPrefix(balances, (a, b) -> a * b);

    if (Arrays.stream(balances).anyMatch(
            value -> !Double.isFinite(value))) {
        throw new ArithmeticException("Non-finite balance");
    }

    return balances;
}