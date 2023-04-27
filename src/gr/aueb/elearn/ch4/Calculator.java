package gr.aueb.elearn.ch4;

import java.io.IOException;
import java.util.Scanner;

/**
 * A simple calculator for sum, div, mul , sub , mod
 */
public class Calculator {
    public static void main(String[] args) throws IOException {
        Scanner in = new Scanner(System.in);
        int num1, num2, result;
        char ch;

        System.out.println("Provide num1 ENTER calculation type ENTER num2 ");

        num1= in.nextInt();
        ch=(char) System.in.read();
        num2=in.nextInt();

        switch(ch) {
            case '+':
                result=num1+num2;
                break;
            case '-':
                result=num1-num2;
                break;
            case '%':
                result=num1%num2;
                break;
            case '*':
                result=num1*num2;
                break;
            case '/':
                result=num1/num2;
                break;
            default:
                result=-1;
                System.out.println("Wrong calculation");
                break;
        }
        System.out.println("The result of the calculation is : " + result);
    }
}
