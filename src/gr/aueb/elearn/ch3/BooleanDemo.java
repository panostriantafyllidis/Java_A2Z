package gr.aueb.elearn.ch3;

import java.util.Scanner;

public class BooleanDemo {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

//Literals
        boolean b1 = true;
        boolean b2 = false;

        int num;
        int absNum;

        /*
         * >, >= , < , <= , == , !=
         */

        System.out.println("Provide a number vol-1");
        num = in.nextInt();

        boolean b3 = (num == 0);
        boolean numIsEven = ((num % 2) == 0);
        boolean numIsOdd = ((num % 2) != 0);


// If-then-else then assign

        if (num > 0) {
            absNum = num;
        } else {
            absNum = -num;
        }

//ternary operator and assignment
        absNum = (num > 0) ? num : -num;


        System.out.println(absNum);

// If-then-else then print
        if (numIsEven) {
            System.out.println("The Number is Even");
        } else {
            System.out.println("The Number is Odd");
        }


//ternary operator and print
        System.out.printf("Number is %s", (numIsEven) ? "even" : "odd");


        /*
         * && (AND) , || (OR) m, ! (NOT)
         */

        System.out.println("Provide a number vol-2");
        num = in.nextInt();

        if ((num != 100) && (numIsEven)) {
            System.out.println("The num is not 100 and is even");
        } else {
            System.out.println("The num is 100 or is not even");
        }

        if ((num % 100) == 0 && !((num % 400) == 0)) {
            System.out.println("The number num is divisible by 100 but not 400");
        }

        in.close();

    }

}