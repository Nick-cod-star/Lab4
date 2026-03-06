
/**
 * Temperature Problem program will ask the user to provide a number, a space, and a letter. 
 * When the user enters f o F, the program will convert from Fahr to Celsius, 
 * and if the user inserts c or C, the temperature will be converted from cels to Fahr. 
 * If the user enters any other letter, the app will hold the user in a 
 * while pit until they provide the correct letters. 

 * @author Cristian Paraschiv
 * @version v1.0
 * @since 03/04/2026
 */
import java.util.Scanner;

public class TempProb {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        String repeat;

        do {
            System.out.print("Enter a number, a space, and C or F: ");
            double temp = keyboard.nextDouble();
            char unit = keyboard.next().toUpperCase().charAt(0);

            // The "While Pit" for validation 
            while (unit != 'C' && unit != 'F') {
                System.out.print("Enter C to convert to F or vice versa: ");
                unit = keyboard.next().toUpperCase().charAt(0);
            }

            if (unit == 'F') {
                double celsius = (temp - 32) * 5 / 9; 
                System.out.printf("%.1fF converted is: %.1fC\n", temp, celsius);
            } else {
                double fahr = temp * 9 / 5 + 32; 
                System.out.printf("%.1fC converted is: %.1fF\n", temp, fahr);
            }

            System.out.print("Do you want to calculate another temp? (yes/no): ");
            repeat = keyboard.next();
        } while (repeat.equalsIgnoreCase("yes")); 
    }
}