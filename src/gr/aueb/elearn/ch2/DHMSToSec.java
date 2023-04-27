package gr.aueb.elearn.ch2;

import java.util.Locale;
import java.util.Scanner;

/**
 * Translates the given Days-Hours-Minutes-Seconds, into the total seconds they consist of.
 *
 * @author P. Triantafyllidis
 */

public class DHMSToSec {

    public static void main(String[] args) {
        final int SEC_PER_DAY = 24 * 3600;
        final int SEC_PER_HOUR = 3600;
        final int SEC_PER_MIN = 60;

        Scanner in = new Scanner(System.in);
        long days, hours, minutes, sec, totalSec;

        System.out.println("Provide the Days,Hours,Minutes and Seconds");
        days = in.nextInt();
        hours = in.nextInt();
        minutes = in.nextInt();
        sec = in.nextInt();

        totalSec = (days * SEC_PER_DAY) + (hours * SEC_PER_HOUR) + (minutes * SEC_PER_MIN) + sec;

        System.out.printf(Locale.ENGLISH, "Total sec : %,d", totalSec);
        in.close();


    }
}
