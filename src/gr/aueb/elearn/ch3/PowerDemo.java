package gr.aueb.elearn.ch3;

import java.util.Scanner;

/**
 * It calculates the power of a^b.
 */

public class PowerDemo {

    public static void main(String[] args) {
//Assigning values to variables
        Scanner in = new Scanner(System.in);
        int a, b;
        long result = 1;
        int i = 1;


        System.out.println("Provide two integer numbers");
        a = in.nextInt();
        b = in.nextInt();

//while
        while (i <= b) {
            result = result * a;
            i++;
        }

//Print results
        System.out.printf("The number %d in the power of %d is: %d", a, b, result);


        in.close();
    }
}