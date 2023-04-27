package gr.aueb.elearn.ch3;

import java.util.Scanner;

/**
 * Create a menu in which the user picks a number and
 * receives a feedback. 0 is exit.
 */

public class WhileMenu {

    public static void main(String[] args) {
//assigning values to variables
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("Please chooce a number from 1 to 3 or 0 to exit");
            choice = sc.nextInt();

            if (choice == 0) {
                System.out.println("You chose 0");
            } else if (choice == 1) {
                System.out.println("You chose 1");
            } else if (choice == 2) {
                System.out.println("You chose 2");
            } else if (choice == 3) {
                System.out.println("You chose 3");
            } else {
                System.out.println("Please only choose 1 to 3 or 0 to exit");

            }
        } while (choice != 0);
        System.out.println("Thank you , Goodnight ");

        sc.close();
    }
}