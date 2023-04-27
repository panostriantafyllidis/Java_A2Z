package gr.aueb.elearn.ch3;

import java.util.Scanner;

/**
 * Calculates the absolute value of a number.
 * using the ternary operator
 */

public class TernaryOperator {

    public static void main(String[] args) {
//Assigning values to variables
        Scanner in = new Scanner(System.in);
        int n, abs;

        System.out.println("Provide the overall taken modules");
        n = in.nextInt();

// Method 1

/*
if (n>=0){
abs=n;
}else {
abs=-n;
}
*/

//Method 2

        abs = (n >= 0 ? n : -n);

        System.out.printf("The absolute of %d is %d", n, abs);
        in.close();
    }
}