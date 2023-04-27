package gr.aueb.elearn.ch4;

import java.io.IOException;

/**
 * It Reads a character until it finds a number
 *
 * @author P. Triantafyllidis
 */
public class CharRead {

    public static void main(String[] args) throws IOException {
        char ch;

        do{
            System.out.printf("Please provide a character");
            ch =(char) System.in.read();
            System.out.println(ch);
            System.in.skip(2);
        } while (ch!='!');
        System.out.println("Goodbye");




    }
}
