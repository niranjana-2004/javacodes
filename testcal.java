package testpkg;
import mymath.calculator;
public class testcal {
    public static void main(String[] args) {
        calculator calc = new calculator();

        double num1 = 20.0;
        double num2 = 5.0;

        double sum = calc.add(num1, num2);
        double difference = calc.subtract(num1, num2);
        double product = calc.multiply(num1, num2);
        double quotient = calc.divide(num1, num2);

        System.out.println("Addition: " + sum);
        System.out.println("Subtraction: " + difference);
        System.out.println("Multiplication: " + product);
        System.out.println("Division: " + quotient);
    }
}
