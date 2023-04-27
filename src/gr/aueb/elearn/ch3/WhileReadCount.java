package gr.aueb.elearn.ch3;

import java.util.Scanner;

/**
 * It reads the user input from std input
 * until it finds a possitive number.
 * It coounts thenegative numbers.
 */

public class WhileReadCount {

    public static void main(String[] args) {
//Assigning values to variables
        Scanner in = new Scanner(System.in);
        int num, counter = 0;

        System.out.println("Provide a number");
        num = in.nextInt();

//while
        while (num < 0) {
            counter++;
            System.out.println("The number is negative. Give next number");
            num = in.nextInt();

        }

//Print results
        System.out.println("The total amount of negative values is: " + counter);


        in.close();
    }
}