package gr.aueb.elearn.ch8;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Showcases the exception-hierarchy with a Try/Catch, so we can place in an order
 * of placing the more specialised first and the generalised last
 */
public class MultipleExceptionsDemo {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        int num1,num2,result;
        try {
            num1 = in.nextInt();
            num2 = in.nextInt();

            result = num1 / num2;

            System.out.println(result);
        }catch (ArithmeticException e1){
            System.out.println("Division by 0 is forbidden");
        }catch (InputMismatchException e2){
            System.out.println("Only provide integer numbers");
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
