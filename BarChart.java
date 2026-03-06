
/**
 * This program uses a combination of random numbers to create a simple visual representation of data.
 * The top half will print out the random number assigned to three int vars, 
 * and the bottom half will have a title. For each integer, print
 * out one star. If less than 100, there is no star.
 *
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 03/04/2026
 */
import java.util.Random;

public class BarChart {
    public static void main(String[] args) {
        Random rand = new Random();
        
        // Generate three random integers from 0 to 999 
        int num1 = rand.nextInt(1000);
        int num2 = rand.nextInt(1000);
        int num3 = rand.nextInt(1000);

        // Top half print the random numbers
        System.out.println("Number 1 is: " + num1);
        System.out.println("Number 2 is: " + num2);
        System.out.println("Number 3 is: " + num3);

        // Bottom half
        System.out.println("\nNUMBER BAR CHART");

        System.out.print("Number 1: ");
        if (num1 < 100) {
            System.out.println("<100 no stars"); 
        } else {
            for (int i = 0; i < (num1 / 100); i++) { 
                System.out.print("*");
            }
            System.out.println();
        }
        
        System.out.print("Number 2: ");
        if (num2 < 100) {
            System.out.println("<100 no stars"); 
        } else {
            for (int i = 0; i < (num2 / 100); i++) { 
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.print("Number 3: ");
        if (num3 < 100) {
            System.out.println("<100 no stars"); 
        } else {
            for (int i = 0; i < (num3 / 100); i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}