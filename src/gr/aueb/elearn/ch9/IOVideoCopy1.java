package gr.aueb.elearn.ch9;

import java.io.FileInputStream;
import java.io.FileOutputStream;

/**
 * Copies a video file. Calculates the copy time.
 * Uses FileInputStream and FileOutputStream while reading and writing
 * one byte at a time
 */
public class IOVideoCopy1 {
    public static void main(String[] args) throws java.io.IOException{
        int b, count=0;
        try(FileInputStream in= new FileInputStream("C:/Users/takis/downloads/Capture1.wmv");
            FileOutputStream out = new FileOutputStream("C:/Users/takis/downloads/Capture1Copy.wmv"))
        {
            long start = System.nanoTime();

            //Copy the file
            while ((b= in.read()) != -1){
                out.write(b);
                count++;

            }
            long end = System.nanoTime();
            long elapsed = end - start;

            System.out.printf("The file with size %d KBytes (%d bytes) has been copied", count/1024, count);
            System.out.printf("Time: %.2f",elapsed / 1_000_000_000.0);
        }
    }
}
