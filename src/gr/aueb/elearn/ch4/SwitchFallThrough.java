package gr.aueb.elearn.ch4;

import java.util.Scanner;

/**
 * Received a number that represents a Rank from the User
 * and shows the appropriate message
 */
public class SwitchFallThrough {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int choice;

       while (true) {
           System.out.println("Please provide number 1 - 10 otherwise 0 to exit");
           choice= in.nextInt();
           if (choice == 0){
               break;
           }

            switch (choice){
                case 1:
                case 2:
                case 3:
                case 4:
                    System.out.println("Bellow baseline");
                    break;
                case 5:
                case 6:
                    System.out.println("Good");
                    break;
                case 7:
                case 8:
                    System.out.println("Very Good");
                    break;
                case 9:
                case 10:
                    System.out.println("Excellent");
                    break;
                default :
                    System.out.println("Provide a number from 1 to 10");
                    break;
            }
        }

        in.close();
    }
}
