import java.util.Scanner;

public class FactorialCalculator {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            // Input as String
            System.out.print("Enter a number: ");
            String str = input.nextLine();

            // Check null or empty
            if (str == null || str.trim().isEmpty()) {
                throw new IllegalArgumentException("Input cannot be null or empty.");
            }

            // Convert String to Integer
            int n = Integer.parseInt(str);

            // Check negative number
            if (n < 0) {
                throw new IllegalArgumentException("Negative numbers are not allowed.");
            }

            int factorial = 1;

            // Calculate factorial with overflow check
            for (int i = 1; i <= n; i++) {
                if (factorial > Integer.MAX_VALUE / i) {
                    throw new ArithmeticException("Integer overflow! Number is too large.");
                }
                factorial *= i;
            }

            System.out.println("Factorial of " + n + " is: " + factorial);

        }
        catch (NumberFormatException e) {
            System.out.println("Error: Invalid integer input.");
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