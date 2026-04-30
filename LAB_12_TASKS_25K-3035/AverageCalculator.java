import java.util.*;

public class AverageCalculator {

    public static void main(String[] args) {

        String[] list = {"10", "20", "abc", "30", "xyz", "40"};

        // Check if list is null or empty
        if (list == null || list.length == 0) {
            System.out.println("Error: List is null or empty.");
            return;
        }

        int sum = 0;
        int count = 0;

        for (String item : list) {
            try {
                int num = Integer.parseInt(item); // Convert String to int
                sum += num;
                count++;
            }
            catch (NumberFormatException e) {
                System.out.println("Invalid integer skipped: " + item);
            }
        }

        // Check if no valid integers were found
        if (count == 0) {
            System.out.println("No valid numeric data found in the list.");
        }
        else {
            double average = (double) sum / count;
            System.out.println("Average of valid integers: " + average);
        }
    }
}