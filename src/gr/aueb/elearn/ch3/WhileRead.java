package gr.aueb.elearn.ch3;

import java.util.Scanner;

/**
 * It read the user input from std input
 * until it finds a possitive number.
 * It ignores all negatives
 */

public class WhileRead {

    public static void main(String[] args) {
//Assigning values to variables
        Scanner in = new Scanner(System.in);
        int num;

        System.out.println("Provide a number");
        num = in.nextInt();

//while
        while (num < 0) {
            System.out.println("The number is negative. Provide a positive number only");
            num = in.nextInt();
        }

// Show results

        System.out.printf("The previous number was %d", num);

        in.close();

    }
}