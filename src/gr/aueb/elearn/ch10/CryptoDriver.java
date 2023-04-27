package gr.aueb.elearn.ch10;

import java.util.Arrays;
import java.util.Scanner;

public class CryptoDriver {


    public static void main(String[] args) {
        /*
        =====================
        Solution from slides
        =====================

        */
        char[] message = {'A', 'l', 'i', 'c', 'e', '#'};

        int[] cipher = CryptoPOJO.encrypt(message);
        for (int i : cipher) {
            System.out.print(i + " ");
        }
        System.out.println();

        char[] decipher = CryptoPOJO.decrypt(cipher);
        assert decipher != null;
        for (char i : decipher) {
            System.out.print(i);
        }
    }
}
