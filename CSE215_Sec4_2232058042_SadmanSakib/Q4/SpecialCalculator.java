package Q4;

public class SpecialCalculator extends Calculator {

    public SpecialCalculator() {
        super();
    }

    public SpecialCalculator(double num1, double num2) {
        super(num1, num2);
    }

    public static double approximateSin(double x, int terms) {
        double sum = 0;
        for (int n = 0; n < terms; n++) {
            double term = Math.pow(-1, n) * Math.pow(x, 2 * n + 1) / factorial(2 * n + 1);
            sum += term;
        }
        return sum;
    }

    public static double approximateCos(double x, int terms) {
        double sum = 0;
        for (int n = 0; n < terms; n++) {
            double term = Math.pow(-1, n) * Math.pow(x, 2 * n) / factorial(2 * n);
            sum += term;
        }
        return sum;
    }

    private static long factorial(int n) {
        long fact = 1;
        for (int i = 2; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
}