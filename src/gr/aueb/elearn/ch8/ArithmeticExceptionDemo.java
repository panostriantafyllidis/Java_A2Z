package gr.aueb.elearn.ch8;

import java.util.Scanner;

/**
 * Showcases the ArithmeticException error
 */
public class ArithmeticExceptionDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a,b,result;

        try {
            System.out.println("Provide two integers for division");
            a = in.nextInt();
            b = in.nextInt();

            result = a / b;

            System.out.println("The division's result is: " + result);
        }catch (ArithmeticException e){
            System.out.println("Dividing by 0 is forbidden");
        }
    }
}
