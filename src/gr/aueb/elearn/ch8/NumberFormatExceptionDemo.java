package gr.aueb.elearn.ch8;

import com.sun.jdi.InvalidTypeException;

import javax.sound.midi.Soundbank;
import java.util.Scanner;

/**
 * Checks the user inputted string, if its number
 */
public class NumberFormatExceptionDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String choice;
        int num;

        while (true) {
            System.out.println("Provide a number");
            choice = in.next();
            if (isInt(choice)){
                num = Integer.parseInt(choice);
                System.out.println("You gave number: " + num);
                if (num == 0) {
                    break;
                }
            } else {
                System.out.println("Improper number given");
            }
        }
        System.out.println("Adios");
    }

    public static boolean isInt (String s) {
        try {
            Integer.parseInt(s);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }

    }
}
