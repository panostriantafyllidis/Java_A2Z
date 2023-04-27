package gr.aueb.elearn.ch3;

import java.util.Scanner;

/**
 * It calculates the n! (Παραγοντικο/factorial).
 * The n factorial is 1*2*3*4*...*n.
 */

public class Factorial {

    public static void main(String[] args) {
//Assigning values to variables
        Scanner in = new Scanner(System.in);
        int n, i = 1;
        int facto = 1;


        System.out.println("Provide an integer number");
        n = in.nextInt();

// while
        while (i <= n) {
            facto = facto * i;
            i++;
        }

//Print results
        System.out.printf("The factorial of %d is : %d", n, facto);


        in.close();
    }
}