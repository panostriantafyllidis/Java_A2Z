package gr.aueb.elearn.ch7;

public class SubstringDemo {
    public static void main(String[] args) {
        String s = "This is Demo";

        for (int i=0;i<s.length(); i++){
            System.out.println(s.substring(i,i+1));
        }
    }
}
