package gr.aueb.elearn.ch10;

/**
 * Showcases the mutual swap of two element of an array , calling the swap method
 *
 * @see #swap(int[], int, int)
 */
public class ArraySwap {
    public static void main(String[] args) {
        int[] ages = {18, 40, 22, 25, 35};

        swap(ages, 0, ages.length - 1);

        for (int age : ages) {
            System.out.print(age + " ");
        }


    }

    /**
     * Swaps the array elements mutually in the positions e1 and e2
     *
     * @param array the array
     * @param e1    position to swap
     * @param e2    position to swap
     */
    public static void swap(int[] array, int e1, int e2) {
        if ((array == null) || (e1 < 0) || (e1 >= array.length) || (e2 < 0) || (e2 >= array.length)) {
            return;
        }

        int tmp = array[e1];
        array[e1] = array[e2];
        array[e2] = tmp;
    }
}
