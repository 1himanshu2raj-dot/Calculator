package calculator;

import java.util.Scanner;

public class CalculatorApp {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("===== CALCULATOR =====");

        System.out.print("Enter first number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter second number: ");
        double num2 = sc.nextDouble();

        int choice = getValidChoice();

        Calculator calculator;

        switch (choice) {

            case 1:
                calculator = new Addition(num1, num2);
                break;

            case 2:
                calculator = new Subtraction(num1, num2);
                break;

            case 3:
                calculator = new Multiplication(num1, num2);
                break;

            case 4:
                calculator = new Division(num1, num2);
                break;

            default:
                calculator = null;
        }

        double result = calculator.calculate();

        System.out.println("Result = " + result);

        sc.close();
    }

    // Recursive method
    public static int getValidChoice() {

        System.out.println("\nSelect Operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        if (choice >= 1 && choice <= 4) {
            return choice;
        }

        System.out.println("Invalid option! Please select again.");

        // Recursion
        return getValidChoice();
    }
}