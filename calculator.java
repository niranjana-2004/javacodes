package mymath;

public class calculator {

    public double add(double a, double b) {
        double sum = a + b;       // ✅ declared before use
        return sum;
    }

    public double subtract(double a, double b) {
        double diff = a - b;      // ✅ declared before use
        return diff;
    }

    public double multiply(double a, double b) {
        double prod = a * b;      // ✅ declared before use
        return prod;
    }

    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Error: Division by zero!");
            return 0;
        }
        double res = a / b;       // ✅ declared before use
        return res;
    }
}
