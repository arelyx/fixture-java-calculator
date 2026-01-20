public class CalculatorTest {

    private static int totalTests = 0;
    private static int passedTests = 0;
    private static int failedTests = 0;

    private static void assertEqual(double expected, double actual, String testName) {
        totalTests++;
        if (Math.abs(expected - actual) < 1e-9) {
            passedTests++;
            System.out.println("  " + testName + " ... PASSED");
        } else {
            failedTests++;
            System.out.println("  " + testName + " ... FAILED");
            System.out.println("    Expected: " + expected + " but got: " + actual);
        }
    }

    private static void assertThrows(Class<? extends Exception> exClass, Runnable action, String testName) {
        totalTests++;
        try {
            action.run();
            failedTests++;
            System.out.println("  " + testName + " ... FAILED");
            System.out.println("    Expected " + exClass.getSimpleName() + " but none was thrown");
        } catch (Exception e) {
            if (exClass.isInstance(e)) {
                passedTests++;
                System.out.println("  " + testName + " ... PASSED");
            } else {
                failedTests++;
                System.out.println("  " + testName + " ... FAILED");
                System.out.println("    Expected " + exClass.getSimpleName() + " but got " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }

    // ---- Addition Tests ----

    private static void testAddPositive() {
        assertEqual(5.0, Calculator.add(2.0, 3.0), "test_add_positive");
    }

    private static void testAddNegative() {
        assertEqual(-5.0, Calculator.add(-2.0, -3.0), "test_add_negative");
    }

    private static void testAddMixed() {
        assertEqual(-1.0, Calculator.add(2.0, -3.0), "test_add_mixed");
    }

    private static void testAddZero() {
        assertEqual(5.0, Calculator.add(5.0, 0.0), "test_add_zero");
    }

    private static void testAddFloats() {
        assertEqual(3.3, Calculator.add(1.1, 2.2), "test_add_floats");
    }

    // ---- Subtraction Tests ----

    private static void testSubtractPositive() {
        assertEqual(2.0, Calculator.subtract(5.0, 3.0), "test_subtract_positive");
    }

    private static void testSubtractNegative() {
        assertEqual(1.0, Calculator.subtract(-2.0, -3.0), "test_subtract_negative");
    }

    private static void testSubtractMixed() {
        assertEqual(5.0, Calculator.subtract(2.0, -3.0), "test_subtract_mixed");
    }

    private static void testSubtractZero() {
        assertEqual(5.0, Calculator.subtract(5.0, 0.0), "test_subtract_zero");
    }

    private static void testSubtractSame() {
        assertEqual(0.0, Calculator.subtract(7.0, 7.0), "test_subtract_same");
    }

    // ---- Multiplication Tests ----

    private static void testMultiplyPositive() {
        assertEqual(15.0, Calculator.multiply(3.0, 5.0), "test_multiply_positive");
    }

    private static void testMultiplyNegative() {
        assertEqual(6.0, Calculator.multiply(-2.0, -3.0), "test_multiply_negative");
    }

    private static void testMultiplyZero() {
        assertEqual(0.0, Calculator.multiply(5.0, 0.0), "test_multiply_zero");
    }

    private static void testMultiplyOne() {
        assertEqual(7.0, Calculator.multiply(7.0, 1.0), "test_multiply_one");
    }

    private static void testMultiplyFloats() {
        assertEqual(6.0, Calculator.multiply(2.5, 2.4), "test_multiply_floats");
    }

    public static void main(String[] args) {
        System.out.println("Running CalculatorTest...");
        System.out.println();

        // Addition
        testAddPositive();
        testAddNegative();
        testAddMixed();
        testAddZero();
        testAddFloats();

        // Subtraction
        testSubtractPositive();
        testSubtractNegative();
        testSubtractMixed();
        testSubtractZero();
        testSubtractSame();

        // Multiplication
        testMultiplyPositive();
        testMultiplyNegative();
        testMultiplyZero();
        testMultiplyOne();
        testMultiplyFloats();

        System.out.println();
        System.out.println("Results: " + totalTests + " tests, " + passedTests + " passed, " + failedTests + " failed");

        System.exit(failedTests > 0 ? 1 : 0);
    }
}
