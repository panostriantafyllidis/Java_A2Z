package gr.aueb.elearn.ch5;
import java.util.Scanner;
/**
 * Show a selection menu
 */
public class MethodMenu {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int choice;

        do {
            showMenu();
            choice = in.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Successful Entry");
                    break;
                case 2:
                    System.out.println("Successful News");
                    break;
                case 3:
                    System.out.println("Successful Delete");
                    break;
                case 4:
                    System.out.println("Successful Research");
                    break;
                case 5:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Please provide number only 1 - 5 ");
                    break;


            }

        }while (choice != 5);

    }

    public static void showMenu() {

        System.out.println("Select : ");
        System.out.println("1. For Entry");
        System.out.println("2. For News");
        System.out.println("3. For Delete");
        System.out.println("4. For Research");
        System.out.println("5. For exit");

    }
}
