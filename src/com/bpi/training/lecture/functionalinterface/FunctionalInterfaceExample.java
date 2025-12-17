package com.bpi.training.lecture.functionalinterface;

public class FunctionalInterfaceExample {

    public static void main(String[] args) {

        MathOperation add = (a, b) -> a + b;

        MathOperation subtract = (a, b) -> a - b;

        MathOperation multiply = (a, b) -> a * b;

        MathOperation divide = (a, b) -> {
            if (b != 0) {
                return a / b;
            } else {
                System.out.println("Cannot divide by zero");
                return 0;
            }
        };

        int num1 = 10;
        int num2 = 5;

        System.out.println("Addition: " + add.operate(num1, num2));
        System.out.println("Subtraction: " + subtract.operate(num1, num2));
        System.out.println("Multiplication: " + multiply.operate(num1, num2));
        System.out.println("Division: " + divide.operate(num1, num2));

    } // End of main method

} // End of FunctionalInterfaceExample