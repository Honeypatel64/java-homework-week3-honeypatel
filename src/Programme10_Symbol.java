import java.util.Scanner;

public class Programme10_Symbol {
    /**
     * Write a java program to input any two number and ask user to enter their symbol (+, -,
     * /, *) find addition, Subtraction, multiplication and division according to their symbol
     * (using if else)
     */
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        // Get input from user
        System.out.print("Enter first number: ");
        double number1 = s.nextDouble();

        System.out.print("Enter second number: ");
        double number2 = s.nextDouble();

        System.out.print("Enter an operator (+, -, *, /): ");
        char operator = s.next().charAt(0);

        s.close();
        calculate(number1, number2, operator);
    }

    public static void calculate(double num1, double num2, char symbol) {
        double result;

        if (symbol == '+') {
            result = num1 + num2;
            System.out.println("Addition of " + num1 + " and " + num2 + " = " + result);
        } else if (symbol == '-') {
            result = num1 - num2;
            System.out.println("Subtraction of " + num1 + " and " + num2 + " = " + result);
        } else if (symbol == '*') {
            result = num1 * num2;
            System.out.println("Multiplication of " + num1 + " and " + num2 + " = " + result);
        } else if (symbol == '/') {
            if (num2 != 0) {
                result = num1 / num2;
                System.out.println("Division of " + num1 + " by " + num2 + " = " + result);
            } else {
                System.out.println("error: add valid number");
            }
        } else {
            System.out.println("Invalid symbol");
        }
    }
}
