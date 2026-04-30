import java.util.Scanner;

public class SentenceProcessor {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {
            // Take sentence input
            System.out.print("Enter a sentence: ");
            String sentence = input.nextLine();

            // Check null or empty
            if (sentence == null || sentence.trim().isEmpty()) {
                throw new IllegalArgumentException("Sentence cannot be null or empty.");
            }

            // Split into words
            String[] words = sentence.trim().split("\\s+");

            // Check if less than two words
            if (words.length < 2) {
                throw new IllegalArgumentException(
                        "Sentence must contain at least two words.");
            }

            // Example operation: Convert to uppercase
            String modifiedSentence = sentence.toUpperCase();

            System.out.println("Modified Sentence: " + modifiedSentence);

        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
        finally {
            input.close();
        }
    }
}