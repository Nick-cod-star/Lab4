
/**
 * This Java application will allow the user to move from the first letter to the end of the word
 * and then spell the results backwords. The output will be the original word
 *
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 03/04/2026
 */
import java.util.Scanner;

public class ReverseWord {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String input;

        do {
            System.out.println("Enter words separated by space ending with 'quit':");
            while (keyboard.hasNext()) {
                String word = keyboard.next();
                if (word.equalsIgnoreCase("quit")) break; 

                // Step 1: Move the first letter to the end 
                String modified = word.substring(1) + word.charAt(0);
                
                // Step 2: Manual reverse (No StringBuilder allowed) 
                String reversed = "";
                for (int i = modified.length() - 1; i >= 0; i--) {
                    reversed += modified.charAt(i);
                }

                if (reversed.equalsIgnoreCase(word)) {
                    System.out.println(word + " works");
                } else {
                    System.out.println(word + " does not work");
                }
            }
            System.out.print("Enter yes to process another line? ");
            input = keyboard.next();
        } while (input.equalsIgnoreCase("yes"));
    }
}