package gr.aueb.elearn.ch2;

import java.util.Scanner;

/**
 * Exchanges Eurpos  to US Dollars.
 *
 * @author P. Triantafyllidias
 * @version 0.1
 * @see EurosToDollars
 */
public class EurosToDollars {

    public static void main(String[] args) {
        final int EUR_TO_USD_CENTS = 110;

        Scanner in = new Scanner(System.in);
        int euros, cents, dollars, remainingCents;

        System.out.println("Please specify the amount of Euros to exchange into US Dollars");
        euros = in.nextInt();
        cents = euros * EUR_TO_USD_CENTS;

        dollars = cents / 100;        //with div we take the upper class elements
        remainingCents = cents % 100; //with mod we take the 2 lower class elements

        System.out.printf("Total US cents: %d\n", cents);
        System.out.printf("USD: %d, US Cents %02d", dollars, remainingCents);


    }
}
