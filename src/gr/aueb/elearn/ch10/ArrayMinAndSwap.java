package gr.aueb.elearn.ch10;

/**
 * Finds the minimum value from an array and swaps its position
 * with the fist value in the array
 */
public class ArrayMinAndSwap {
    public static void main(String[] args) {
        int[] ages = {5, 7, 1, 4, 2};

        int min = arrayMin(ages);

        System.out.printf("The minimum number is %d in the position %d%n", ages[min], min);

        System.out.println("Also here is the swap of the value of the first position of the array with the min value");
        ArraySwap.swap(ages,0,arrayMin(ages));
        for (int age : ages) {
            System.out.print(age + " ");
        }
    }

    /**
     * Finds the minimum number of an array
     *
     * @param array the table that holds the numbers
     * @return the position of the min number
     */
    public static int arrayMin(int[] array) {

        int minPosition = 0;

        for (int i = 1; i < array.length; i++) {
            if (array[i] < array[minPosition]) {
                minPosition = i;
            }

        }
        return minPosition;
    }

}
