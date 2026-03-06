
/**
 * This Java program will perform a character frequency analysis on a specific text.
 * It bridges the gap between user input and iterative logic to point out
 * how many times a particular character appears in a string.
 *
 *@author Cristian Paraschiv
 * @version v1.0
 * @since 03/04/2026
 */
    import java.util.Scanner;

public class CharacterAssessor {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);

        // String to be assessed 
        System.out.print("Enter a String: ");
        String phrase = keyboard.nextLine(); 

        // The character to be assessed 
        System.out.print("Enter the char to be assessed: ");
        String charInput = keyboard.nextLine();

        // Ensure there is no junk
        char targetChar = charInput.trim().charAt(0);

        int count = 0;

        // Use a loop to complete the assessment 
        for (int i = 0; i < phrase.length(); i++) {
            if (phrase.charAt(i) == targetChar) {
                count++;
            }
        }
 
        System.out.println("In the phrase: " + phrase);
        System.out.println("There are " + count + " " + targetChar + "'s");
        
        keyboard.close();
    }
}