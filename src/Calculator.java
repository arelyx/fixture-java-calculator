public class Calculator {

    /**
     * Adds two numbers.
     */
    public static double add(double a, double b) {
        return a + b;
    }

    /**
     * Subtracts the second number from the first.
     */
    public static double subtract(double a, double b) {
        return a - b;
    }

    /**
     * Multiplies two numbers.
     */
    public static double multiply(double a, double b) {
        return a * b;
    }

    /**
     * Divides the first number by the second.
     * Throws ArithmeticException if divisor is zero.
     */
    public static double divide(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a / b;
    }

    /**
     * Raises the base to the given exponent.
     */
    public static double power(double base, double exp) {
        return Math.pow(base, exp);
    }

    /**
     * Returns the remainder of dividing a by b.
     * Throws ArithmeticException if divisor is zero.
     */
    public static double modulo(double a, double b) {
        if (b == 0) {
            throw new ArithmeticException("Cannot divide by zero");
        }
        return a % b;
    }
}
