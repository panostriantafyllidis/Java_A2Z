package gr.aueb.elearn.ch2;

import java.util.Scanner;

/**
 * Breaks down the total given Euros, into 500, 100, 50, 20, 10 euro banknotes, as well as 1 euro coins.
 * <p>
 * example: 1204 euro is 2 banknotes of 500 euro, 2 banknotes of 100 euro, 0 banknotes of 50,20,10 euro
 * and 4 euro coins.
 *
 * @author P. Triantafyllidis
 */

public class EuroModDemo {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long remainingEuro;
        long euro500, euro100, euro50, euro20, euro10;
        System.out.println("Provide the total amount of Euros ");
        remainingEuro = in.nextLong();

        euro500 = remainingEuro / 500;
        remainingEuro = remainingEuro % 500;

        euro100 = remainingEuro / 100;
        remainingEuro = remainingEuro % 100;

        euro50 = remainingEuro / 50;
        remainingEuro = remainingEuro % 50;

        euro20 = remainingEuro / 20;
        remainingEuro = remainingEuro % 20;

        euro10 = remainingEuro / 10;
        remainingEuro = remainingEuro % 10;

        System.out.printf("EURO500: %d\tEURO100: %d\tEURO50: %d\tEURO20: %d\tEURO10: %d\tEUR1: %d",
                euro500, euro100, euro50, euro20, euro10, remainingEuro);

    }
}
