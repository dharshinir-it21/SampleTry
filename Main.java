import java.util.*;
public class Main {

    public static void main(String[] args) {
        // Define the numbers and the operation
        double number1 = 10.5;
        double number2 = 5.2;
        char operation = '+'; // Can be '+', '-', '*', or '/'

        double result = 0;

        // Perform the calculation based on the operation
        switch (operation) {
            case '+':
                result = number1 + number2;
                break;
            case '-':
                result = number1 - number2;
                break;
            case '*':
                result = number1 * number2;
                break;
            case '/':
                // Handle division by zero
                if (number2 != 0) {
                    result = number1 / number2;
                } else {
                    System.out.println("Error: Division by zero is not allowed.");
                    return; // Exit the program if division by zero occurs
                }
                break;
            default:
                System.out.println("Error: Invalid operation specified.");
                return; // Exit the program for an invalid operation
        }

        // Print the result
        System.out.println("The result of " + number1 + " " + operation + " " + number2 + " = " + result);
    }
}