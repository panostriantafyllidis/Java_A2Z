package gr.aueb.elearn.ch10;

/**
 * Checks if a sentence is a palindrome
 * @see #isPalindrome(char[], int, int)
 */
public class Palindrome {
    public static void main(String[] args) {
        // !!!!  ====> Parameters and Variable names are separate entities across methods
        final int LEN=100;
        int high=0;
        char ch;
        char[] sentence= new char[LEN];
        boolean isPal;

        try{
            System.out.println("Provide a word or sentence to check if its a Palindrome");
            do{
                ch=(char) System.in.read();
                if(Character.isLetter(ch)){
                    sentence[high++]=Character.toUpperCase(ch);
                }
            }  while((ch != '.') && (high<LEN));

            isPal=isPalindrome(sentence, 0, high-1);

            System.out.printf("The sentence/word, is%s a Palindrome", (isPal) ? "" : " not");

        }catch (java.io.IOException e){
            System.out.println("ERROR I/O");
        }

    }

    /**
     * Checks if the sentence is a Palindrome .
     *
     * @param sentence the parameter to check
     * @param low the table index of the first letter
     * @param high the table index of the last letter
     * @return true if its palindrome and false if it isn't
     */
    public static boolean isPalindrome(char[] sentence, int low, int high) {
        int i = low,  j = high;
        boolean isPal=true;

        if(sentence==null) return false;

        while ( (i<j) && (isPal) ){

            isPal=(sentence[i++]== sentence[j--]);

        }
        return isPal;

    }
}
