package gr.aueb.elearn.ch5;


import java.util.Scanner;

/**
 * Check whether a triangle is a rectangle
 */

public class RightTriangle {
    public static void main(String[] args) {

        final double EPSILON=0.05;
        Scanner in= new Scanner(System.in);
        double a,b,c;
        boolean isRight= false;

        System.out.println("Provide the Triangle parameters");
        a = in.nextDouble();
        b = in.nextDouble();
        c = in.nextDouble();

        System.out.printf("%.4f %.4f%n", a*a , (b*b + c*c));
        isRight= (Math.abs(a*a-b*b-c*c) <= EPSILON);
        System.out.printf("The triangle is%s triangle", (isRight) ? "" : "not");

    }
}
