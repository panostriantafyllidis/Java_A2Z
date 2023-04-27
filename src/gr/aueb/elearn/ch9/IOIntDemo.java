package gr.aueb.elearn.ch9;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Locale;
import java.util.Scanner;

/**
 * Reads from a file of integers and
 * writes in a new file the sum and average of the numbers.
 */
public class IOIntDemo {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("C:/Users/takis/downloads/IOtestfile1.txt"));
        PrintStream ps = new PrintStream("C:/Users/takis/downloads/IOtestfile2.txt");
        String token;
         int num=0,sum=0,count=0;
        double average=0.0;

        while ( sc.hasNext()){
            token=sc.next();
            if(isInt(token)) {
                num = Integer.parseInt(token);
                count++;
                sum += num;

            }
        }
        average =(double)sum/count;
        ps.printf("The sum is %d%n",sum);
        ps.printf(Locale.ENGLISH,"The average is %.2f",average);

        sc.close();
        ps.close();
    }

    /**
     * Check if this String s is a number
     * @param s , the string to validate
     * @return true, if the s is a number otherwise returns false
     */
    public static boolean isInt(String s){
        try{
            Integer.parseInt(s);
            return true;
        }catch(NumberFormatException e){
            return false;
        }
    }
}
