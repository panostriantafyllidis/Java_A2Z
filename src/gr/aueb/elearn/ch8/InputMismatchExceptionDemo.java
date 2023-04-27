package gr.aueb.elearn.ch8;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Checks the validity of user input and gives appropriate message
 */
public class InputMismatchExceptionDemo {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        int age;
        try{
            while (true) {

                System.out.println("Provide a propper age");
                age = in.nextInt();

                if ((age < 0) || age > 100) {
                    System.out.println("Not a properer age, you are older than 0 and younger than 100 , bro");
                } else if (age == 0) {
                    break;
                } else {

                    System.out.println("Your age is : " + age);
                }
            }
        }catch (InputMismatchException e) {
            System.out.println("Numbers only");
            in.nextLine();
        }finally {
            try {
                in.close();
            } catch (Exception e1){
                e1.printStackTrace();
            }
        }
    }
}

