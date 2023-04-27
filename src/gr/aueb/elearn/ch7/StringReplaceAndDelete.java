package gr.aueb.elearn.ch7;

/**
 * Replaces and deletes a char from a string
 */
public class StringReplaceAndDelete {
    public static void main(String[] args) {
        String s = "Java - AUEB";
        s=s.replace("-","&");
        System.out.println(s);

        s=s.replace("&","");
        System.out.println(s);
    }
}
