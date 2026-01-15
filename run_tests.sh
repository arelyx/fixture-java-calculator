#!/bin/bash
# Compile and run calculator tests
set -e

mkdir -p build
javac -d build src/Calculator.java tests/CalculatorTest.java
java -cp build CalculatorTest
