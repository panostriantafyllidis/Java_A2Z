package gr.aueb.elearn.ch8;

/**
 * Showcases the ArrayIndexOOBException error
 */
public class ArrayIndexOOBException {
    public static void main(String[] args) {
        int[] grades = {1, 5, 9, 10};

        try {
            for (int i = 0; i < grades.length; i++) {
                System.out.println(grades[i]);

            }
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Out of bounds");

        }
    }
}
