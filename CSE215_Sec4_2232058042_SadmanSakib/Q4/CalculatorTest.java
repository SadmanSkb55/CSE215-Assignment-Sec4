package Q4;
import java.util.Scanner;

public class CalculatorTest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter angle x: ");
        double x = sc.nextDouble();
        System.out.print("Enter number of terms: ");
        int terms = (int) sc.nextDouble();

        SpecialCalculator calc = new SpecialCalculator();
        calc.setNum1(x);
        calc.setNum2(terms);

        System.out.println("Add: " + calc.add());
        System.out.println("Subtract: " + calc.subtract());
        System.out.println("Multiply: " + calc.multiply());
        System.out.println("Divide: " + calc.divide());

        double approxSin = SpecialCalculator.approximateSin(calc.getNum1(), (int) calc.getNum2());
        double approxCos = SpecialCalculator.approximateCos(calc.getNum1(), (int) calc.getNum2());

        double actualSin = Math.sin(x);
        double actualCos = Math.cos(x);

        System.out.println("Approx sin: " + approxSin);
        System.out.println("Approx cos: " + approxCos);

        double errorSin = Math.abs((actualSin - approxSin) / actualSin) * 100;
        double errorCos = Math.abs((actualCos - approxCos) / actualCos) * 100;

        System.out.println("Sin percentage error: " + errorSin + "%");
        System.out.println("Cos percentage error: " + errorCos + "%");

        sc.close();
    }
}