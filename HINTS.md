# Java Calculator - TestRunner Hints

## Project Overview

This is a Java calculator library with static utility methods for basic arithmetic
operations. There are no external dependencies; the project compiles with `javac` and
runs with `java` directly.

## Architecture

### Calculator Class (`src/Calculator.java`)

A single class with static methods:

- `add(double a, double b)` — Returns the sum of two numbers.
- `subtract(double a, double b)` — Returns the difference (a - b).
- `multiply(double a, double b)` — Returns the product.
- `divide(double a, double b)` — Returns the quotient (a / b). Should throw
  `ArithmeticException` when the divisor is zero.
- `power(double base, double exp)` — Returns base raised to the exponent using `Math.pow`.
- `modulo(double a, double b)` — Returns the remainder (a % b). Throws
  `ArithmeticException` when the divisor is zero.

### Test Runner (`tests/CalculatorTest.java`)

A self-contained test runner (no JUnit dependency). Each test method calls helper
assertions (`assertEqual` for value comparison, `assertThrows` for expected exceptions)
and prints PASS or FAIL for each test. The process exits with code 1 if any test fails.

## Key Behaviors

- Both `divide` and `modulo` are expected to validate their inputs and throw
  `ArithmeticException` for zero divisors.
- Java's floating-point division by zero produces `Infinity` rather than throwing an
  exception, so explicit validation is necessary for correct error handling.
- The `modulo` method properly validates for zero divisors.
- The test suite has 29 tests covering all six operations, including edge cases like
  zero, negative numbers, and floating-point precision.

## Build & Run

```bash
bash run_tests.sh
```

This compiles both source and test files into `build/` and runs the test suite.
