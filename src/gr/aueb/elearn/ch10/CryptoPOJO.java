package gr.aueb.elearn.ch10;


import java.util.Arrays;

/**
 * • Κωδικοποίησε τον 1ο χαρακτήρα του
 * μηνύματος με την ακέραια τιμή που
 * αντιστοιχεί σε αυτόν (από τον κώδικα ASCII)
 * • Κωδικοποίησε του επόμενους χαρακτήρες: (α)
 * προσθέτοντας την ακέραια ASCII τιμή του
 * καθένα από αυτούς με τον κωδικό του
 * προηγούμενού του, (β) παίρνοντας το
 * υπόλοιπο της διαίρεσης του αθροίσματος
 * αυτού διά μία σταθερά
 * • Η σταθερά ονομάζεται κλειδί (key)
 * κρυπτογράφησης και (υποτίθεται πως) είναι
 * μυστική
 * • Υποθέτουμε πως τα μηνύματα τελειώνουν με
 * τον χαρακτήρα #
 * • Γράψτε ένα πρόγραμμα java που να υλοποιεί
 * τον αλγόριθμο κρυπτογράφησης έτσι ώστε το
 * κωδικοποιημένο μήνυμα που προκύπτει να είναι
 * μία ακολουθία ακεραίων που τελειώνει με -1
 * • Γράψτε και τον αλγόριθμο αποκρυπτογράφησης
 * που λαμβάνει ως είσοδο μία ακολουθία
 * ακεραίων που τελειώνει με -1 και υπολογίζει το
 * αρχικό μήνυμα
 */


public class CryptoPOJO {

    /*
    =====================
    Solution from slides
    =====================
    */
    public static int[] encrypt(char[] message) {
        if (message == null) return null;

        final int KEY = 300, CIPHER_END = -1;
        int[] cipher = new int[100];
        int pivot = 0;

        int ch = message[pivot];
        if (ch == '#') {
            return null;
        }

        int charCipher = ch;
        cipher[pivot++] = charCipher;
        int previous = charCipher;

        while ((ch = message[pivot]) != '#') {
            charCipher = (ch + previous) % KEY;
            cipher[pivot++] = charCipher;
            previous = charCipher;
        }

        cipher[pivot++] = CIPHER_END;
        return Arrays.copyOfRange(cipher, 0, pivot);
    }

    public static char[] decrypt(int[] cipher) {

        char[] decipher = new char[100];
        int pivot = 0;
        char charDecipher;
        final int KEY = 300;

        int current = cipher[pivot];
        if (current == -1) {
            return null;
        }
        decipher[pivot++] = (char) current;
        int previousCode = current;

        while ((current = cipher[pivot]) != -1) {

            charDecipher = (char) (KEY + current - previousCode);
            while (charDecipher > KEY) charDecipher -= KEY;
            decipher[pivot++] = charDecipher;
            previousCode = current;
        }
        return Arrays.copyOfRange(decipher, 0, pivot);
    }


}