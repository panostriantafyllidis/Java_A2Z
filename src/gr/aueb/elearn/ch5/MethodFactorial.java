package gr.aueb.elearn.ch5;

import java.util.Scanner;

/**
 * Set a Method that calculates the n! and
 * a main() that checks the method's functionality
 *
 */

public class MethodFactorial {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int facto, n ;

        System.out.println("Provide an integer");
        n = in.nextInt();
        facto= factorial(n);

        System.out.println("The Factorial of "+n+" is "+facto);
    }

    public static int factorial(int n) {
        int facto = 1;

        for (int i=1; i <=n ; i++){
            facto=facto*i;
        }
        return facto;
    }
}
