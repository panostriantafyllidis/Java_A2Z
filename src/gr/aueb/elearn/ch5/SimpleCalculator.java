package gr.aueb.elearn.ch5;

import java.util.Scanner;

/**
 * What the name says, a simple calculator (Using methods for calculations)
 */

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        int choice;
        int num1 = 0, num2 = 0;

        do {
            showMenu();
            choice = in.nextInt();

            if ((choice>=1) && (choice <=5)){
                System.out.println("Give two numbers");
                num1= in.nextInt();
                num2= in.nextInt();
            }
            switch (choice){
                case 1:
                    System.out.println("Sum : "+ add(num1,num2));
                    break;
                case 2:
                    System.out.println("Sub : "+ sub(num1,num2));
                    break;
                case 3:
                    System.out.println("Mul : "+ mul(num1,num2));
                    break;
                case 4:
                    System.out.println("Div : "+ div(num1,num2));
                    break;
                case 5:
                    System.out.println("Mod : "+ mod(num1,num2));
                    break;
                case 6:
                    System.out.println("Goodbye");
                    break;
                default:
                    System.out.println("Provide number ONLY 1-6");
                    break;
            }
        }while (choice!=6);

    }

    public static int add(int num1, int num2) {
        return num1+num2;
    }

    public static int sub(int num1, int num2) {
        return num1-num2;

    }

    public static int mul(int num1, int num2) {
        return num1*num2;

    }

    public static int div(int num1, int num2) {
        return num1/num2;

    }

    public static int mod(int num1, int num2) {
        return num1%num2;

    }

    public static void showMenu() {
        System.out.println("Select action: ");
        System.out.println("1. Add");
        System.out.println("2. Sub");
        System.out.println("3. Mal");
        System.out.println("4. Div");
        System.out.println("5. Mod");
        System.out.println("6. Exit");




    }
}





