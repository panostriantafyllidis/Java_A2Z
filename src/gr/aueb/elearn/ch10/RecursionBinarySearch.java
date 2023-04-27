package gr.aueb.elearn.ch10;

/**
 *
 */
public class RecursionBinarySearch {
    public static void main(String[] args) {
        int[] ages = {3,18,40,50,64,74};

        int n = binarySearch(ages, 74 , 0,ages.length -1);
        if ( n!= -1){
            System.out.printf("The age %d is located in position %d", ages[n], n);
        }else {
            System.out.println(" The age is not in the table");
        }

    }

    /**
     * Finds an element of a table array with binary search
     *
     * @param array the table
     * @param value the value im looking for
     * @param low   the low end of the table
     * @param high  the high end of the table
     * @return the location of the value if found, otherwise -1
     */
    public static int binarySearch(int[] array, int value, int low, int high) {
        if (high < low) return -1; // Not Found

        int median = (low + high) / 2;

        if (value == array[median]) return median; //found

        if (value < array[median]) {
            return binarySearch(array, value, low, median - 1);
        } else {
            return binarySearch(array, value, median + 1, high);
        }
    }
}
