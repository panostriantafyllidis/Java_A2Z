package gr.aueb.elearn.ch3;

import java.util.Scanner;

/**
 * Input the number of "class modules" taken,
 * as well as the overall grade
 * and calculates the average grade-per-class.
 */

public class Grades {

    public static void main(String[] args) {
//Assigning values to variables
        Scanner in = new Scanner(System.in);
        int n, gradesum, average;

        System.out.println("Provide the overall taken modules");
        n = in.nextInt();
        System.out.println("Provide the total given grade");
        gradesum = in.nextInt();

        if (n != 0) {
            average = gradesum / n;
            if (average >= 8) {
                System.out.printf("Average grade : %d--Excellent", average);
            } else if (average >= 6) {
                System.out.printf("Average grade : %d--Very Good", average);
            } else if (average >= 5) {
                System.out.printf("Average grade : %d--Good", average);
            } else {  // <5
                System.out.printf("Average grade : %d--Failed", average);
            }

        } else {
            System.out.printf("The number of modules cant be 0");
        }


        in.close();
    }
}