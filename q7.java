import java.util.Scanner;

/**
 * Write a description of class q7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class q7
{
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    char choice = 'y';

    while (choice == 'y' || choice == 'Y') {  // loop continues if y or Y
        System.out.println("Enter first number:");
        double num1 = scan.nextDouble();

        System.out.println("Enter second number:");
        double num2 = scan.nextDouble();

        System.out.println("Choose the operation (+, -, *, /):");
        char operator = scan.next().charAt(0);

        double result = 0;
        boolean valid = true;

        switch (operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                if (num2 != 0) {
                    result = num1 / num2;
                } else {
                    System.out.println("Cannot divide by zero!");
                    valid = false;
                }
                break;
            default: 
                System.out.println("Invalid operator entered!"); 
                valid = false;
        }

        if (valid) {
            System.out.println("Result: " + num1 + " " + operator + " " + num2 + " = " + result);
        }

        // Ask if user wants to continue
        System.out.println("Do you want to continue? (y/n)");
        choice = scan.next().charAt(0);
        }

    System.out.println("Thank you for using the calculator!");
    }
}
