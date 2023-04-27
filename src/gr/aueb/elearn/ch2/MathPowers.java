package gr.aueb.elearn.ch2;

import java.util.Scanner;

/**
 * Calculates the square root and cube of a provided number.
 * It used the pre-fixed method of Math.pow() of the Math class.
 *
 * @author P. Triantafyllidis
 */

public class MathPowers {


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int num;

        System.out.printf("Provide a number");
        num = in.nextInt();

        System.out.printf("Num: %d\tSquare: %d\tCube: %d", num, (int) Math.pow(num, 2), (int) Math.pow(num, 3));
        in.close();


    }
}
