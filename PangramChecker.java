import java.util.Scanner;

public class PangramChecker {

    
    public static boolean isPangram(String sentence) {
        // Boolean array to track presence of each alphabet letter (a-z)
        boolean[] alphabetPresent = new boolean[26];

        // Convert the sentence to lowercase to handle case-insensitivity
        sentence = sentence.toLowerCase();

        // Iterate through each character in the sentence
        for (char ch : sentence.toCharArray()) {
            // Check if the character is a lowercase alphabet letter
            if (ch >= 'a' && ch <= 'z') {
                // Mark the corresponding letter as present
                alphabetPresent[ch - 'a'] = true;
            }
        }

        // Check if all letters from 'a' to 'z' are present
        for (boolean isPresent : alphabetPresent) {
            if (!isPresent) {
                // If any letter is missing, it's not a pangram
                return false;
            }
        }

        // All letters are present
        return true;
    }

    public static void main(String[] args) {
        // Create a Scanner object to read input from the user
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter a sentence
        System.out.println("🔍 Enter a sentence to check if it's a pangram:");
        String inputSentence = scanner.nextLine();

        // Call the isPangram method and display the result
        if (isPangram(inputSentence)) {
            System.out.println("✅ The sentence is a pangram.");
        } else {
            System.out.println("❌ The sentence is NOT a pangram.");
        }

        // Close the scanner to avoid resource leaks
        scanner.close();
    }
}
