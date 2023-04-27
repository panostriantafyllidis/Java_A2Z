package gr.aueb.elearn.ch7;

/**
 * Creates and prints out characters of a string , one by one
 */
public class StringCreateAndTraverse {
    public static void main(String[] args) {
        String s= "AUEB";

        for (int i = 0; i < s.length(); i++){
            System.out.print(s.charAt(i));
        }
        System.out.println(); //changing line between different outputs

        for (int i = s.length() - 1; i>=0; i--){
            System.out.print(s.charAt(i));
        }


    }

}
