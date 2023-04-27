package gr.aueb.elearn.ch9;

import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.io.PrintWriter;

/**
 * Prints out characters into a text file,
 * using the PrintStream and PrintWriter
 */
public class IOFilePrint {
    public static void main(String[] args) { // [Option 1] throws FileNotFoundException {

        //[Option 2]
        try (PrintStream ps = new PrintStream("C:/Users/takis/downloads/IOtestfile1.txt");
             PrintWriter pw = new PrintWriter("C:/Users/takis/downloads/IOtestfile2.txt"))
        {
            ps.println("Hello World2! From PrintStream");
            pw.println("Hello World2! From PrintWriter");

        }catch (FileNotFoundException e){
            System.out.println("File Not Found");
        }
    }
}
