package gr.aueb.elearn.ch9;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

/**
 * Creates a PrintStream and a PrintWriter
 * with the following attributes:
 * 1. Auto-Flush
 * 2. Encoding UTF-8
 * 3. File Append
 * 4. Locale
 */

public class IOGenericFilePrint {
    public static void main(String[] args) {
        try{
            PrintStream ps = new PrintStream(new FileOutputStream("C:/Users/takis/downloads/IOtestfile1.txt", true),true,"UTF-8");
            PrintWriter pw = new PrintWriter(new OutputStreamWriter(new FileOutputStream("C:/Users/takis/downloads/IOtestfile2.txt", true), StandardCharsets.UTF_8),true);

            ps.printf(Locale.US, "%.2f%n", 7.45);
            pw.printf(Locale.getDefault(),"%.2f%n",8.75);

            ps.close();
            pw.close();

        }catch(FileNotFoundException e){
            System.out.println("File Not Found");
        }catch(UnsupportedEncodingException e1){
            e1.printStackTrace();
        }


    }
}
