package gr.aueb.elearn.ch7;

import java.util.Scanner;

/**
 * Copies , concatenates and compares two strings
 */
public class StringCopyConcatEquals {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s1, s2;

        System.out.println("Provide a string");
        s1 = in.next();
        //copy of s1 to s2;
        s2 = s1;
        //Concatenate - s1+s2 new string
        s2 = s1.concat(s2);

        System.out.println("s1= " + s1 + " s2= " + s2);
        //Compare
        if ((s1 != null) && (s1.equals(s2))) {
            System.out.println("The two strings are the same");
        } else {
            System.out.println("The two strings are not the same");
        }
    }
}
