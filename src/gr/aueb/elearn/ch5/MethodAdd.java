package gr.aueb.elearn.ch5;

import java.util.Scanner;

/**
 * Calculates the sum of two integers , with the use of method.
 */
public class MethodAdd {
    public static void main(String[] args) {
        int a= 5 , b =12;
        int sum;

        sum= add(a,b);

        System.out.println("The sum is : "+sum);


    }

    public static int add(int a, int b) {
        return a + b ;

    }
}
