package gr.aueb.elearn.ch2;

import jdk.jshell.Snippet;

import java.util.Scanner;

/**
 * Makes the total seconds provided by the user into the corresponding total Days , Hours, Minutes and Seconds.
 *
 * @author P. Triantafyllidis
 */

public class TimeToDHMS {

    public static void main(String[] args) {
        final int SEC_PER_DAY = 24 * 3600;
        final int SEC_PER_HOUR = 3600;
        final int SEC_PER_MIN = 60;

        Scanner in = new Scanner(System.in);
        long remainingTotalSec, days, hours, minutes;

        System.out.println("Please provide the total Seconds : ");
        remainingTotalSec=in.nextLong();

        days = remainingTotalSec / SEC_PER_DAY ;
        remainingTotalSec=remainingTotalSec % SEC_PER_DAY;

        hours = remainingTotalSec / SEC_PER_HOUR;
        remainingTotalSec = remainingTotalSec % SEC_PER_HOUR;

        minutes = remainingTotalSec / SEC_PER_MIN;
        remainingTotalSec = remainingTotalSec % SEC_PER_MIN;

        System.out.printf("DAYS: %d\tHOURS: %d\tMINUTES: %d\tSECONDS: %d",
                days,hours,minutes,remainingTotalSec);


    }
}
