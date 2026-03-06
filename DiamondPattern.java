
/**
 * This Java application this program will generate a symmetrical diamond pattern
 * in the console. It uses a structured approach to ensure the diamond always has
 * a distinct "center" by forcing the width to be an odd number.
 * If the user enters an even number, the program will automatically increments it by 1.
 * For the top half the program calculates the necessary leading spaces for each row using 
 * a nested loop, while for the bottom half program initiates a second set of nested loops that
 * mirrors the top half but in reverse.
 * 
 * 
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 03/04/2026
 */
    import java.util.Scanner;

public class DiamondPattern {
    public static void main(String[] args) {
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter max width: ");
        int width = keyboard.nextInt();

        if (width % 2 == 0) width++; 

        int mid = width / 2;

        // Top Half 
        for (int i = 0; i <= mid; i++) {
            for (int j = 0; j < mid - i; j++) System.out.print(" ");
            for (int j = 0; j < (2 * i + 1); j++) System.out.print("*");
            System.out.println();
        }

        // Bottom Half
        for (int i = mid - 1; i >= 0; i--) {
            for (int j = 0; j < mid - i; j++) System.out.print(" ");
            for (int j = 0; j < (2 * i + 1); j++) System.out.print("*");
            System.out.println();
        }
    }
}