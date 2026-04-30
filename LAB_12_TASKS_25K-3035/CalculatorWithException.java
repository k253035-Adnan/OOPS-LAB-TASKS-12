import java.util.Scanner;

public class CalculatorWithException {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            // Input first number
            System.out.print("Enter first number: ");
            String str1 = input.nextLine();

            if (str1 == null || str1.trim().isEmpty()) {
                throw new IllegalArgumentException("First number cannot be empty.");
            }

            // Input second number
            System.out.print("Enter second number: ");
            String str2 = input.nextLine();

            if (str2 == null || str2.trim().isEmpty()) {
                throw new IllegalArgumentException("Second number cannot be empty.");
            }

            // Convert to double
            double num1 = Double.parseDouble(str1);
            double num2 = Double.parseDouble(str2);

            // Choose operation
            System.out.print("Enter operation (+, -, *, /): ");
            char op = input.next().charAt(0);

            double result = 0;

            switch (op) {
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
                    if (num2 == 0) {
                        throw new ArithmeticException("Cannot divide by zero.");
                    }
                    result = num1 / num2;
                    break;

                default:
                    throw new IllegalArgumentException("Invalid operator.");
            }

            System.out.println("Result: " + result);
        }
        catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid numeric values.");
        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        catch (ArithmeticException e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            input.close();
        }
    }
}