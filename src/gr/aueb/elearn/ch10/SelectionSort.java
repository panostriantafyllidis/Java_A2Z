package gr.aueb.elearn.ch10;

/**
 * Sorts a table array  using Selection Sort
 *
 * @see #selectionSort(int[])
 */
public class SelectionSort {
    public static void main(String[] args) {
        int[] marks = {3, 5, 1, 8, 9};
        selectionSort(marks);

        for (int mark : marks) {
            System.out.print(mark + " ");
        }
    }

    /**
     * sorts an array table using
     * the Selection Sort method
     *
     * @param array the array table
     */
    public static void selectionSort(int[] array) {
        int minPosition, tmp;

        for (int i = 0; i < array.length; i++) {

            minPosition = i;
            for (int j = i + 1; j < array.length; j++) {
                if (array[j] < array[minPosition]) {
                    minPosition = j;
                }
            }
            tmp = array[i];
            array[i] = array[minPosition];
            array[minPosition] = tmp;
        }
    }
}
