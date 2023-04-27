package gr.aueb.elearn.ch8;

public class ExceptionReadDemo {
    public static void main(String[] args) { //throws java.io.IOException
        try{
            System.out.println("Provide character");
            char c=(char) System.in.read();
        }catch(java.io.IOException e){
            System.out.println("Read Error");
        }
    }
}
