package gr.aueb.elearn.ch7;

import java.util.Scanner;

public class StringSearch {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        String s;

        System.out.println("Provide a Char/numb word");
        s=in.next();

        //Search for char A
        System.out.printf("The char A %s included in the word %s\n", (s.contains("A")) ? "is"  : " is not", s);
        System.out.printf("%s", (s.contains("A")) ? (String.format("Position : %d", s.indexOf("A")+1)) : "");
    }
}
