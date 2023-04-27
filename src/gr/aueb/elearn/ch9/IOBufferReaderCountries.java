package gr.aueb.elearn.ch9;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.PrintStream;
import java.io.*;

/**
 * Reads a txt file with <Country Name> <City Names>
 * and writes in separate files for each country.
 */
public class IOBufferReaderCountries {
    public static void main(String[] args)  {

        try(
        BufferedReader br = new BufferedReader(new FileReader("C:/Users/takis/downloads/countries.txt"));
        PrintStream psGR = new PrintStream("C:/Users/takis/downloads/Greece.txt");
        PrintStream psUK = new PrintStream("C:/Users/takis/downloads/UK.txt");
        PrintStream psDE = new PrintStream("C:/Users/takis/downloads/Germany.txt"))
        {

            String line;
            while ((line = br.readLine()) != null) {
                String[] split = line.split(" ");
                switch (split[0]) {
                    case "Greece":
                        psGR.println("GR Cities");
                        printCities(psGR, split);
                        break;
                    case "UK":
                        psUK.println("UK Cities");
                        printCities(psUK, split);
                        break;
                    case "Germany":
                        psDE.println("DE Cities");
                        printCities(psDE, split);
                        break;
                    default:
                        System.err.println("Wrong Country");
                        break;
                }

            }
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    /**
     * Prints the cities in their corresponding files
     * @param ps the flow with which we print the cities
     * @param cities the table of the cities (split)
     */

    public static void printCities(PrintStream ps, String[] cities) {
        for (int i=1; i<cities.length; i++){
            ps.print(cities[i].trim().toUpperCase() + " ");
        }
    }
}
