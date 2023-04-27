package gr.aueb.elearn.ch6;

/**
 * Sets a table with the grades of each student.
 * It then shows the frequency of each grade,
 * using the for-each statement
 */
public class GradesFrequency {
    public static void main(String[] args) {
        int[] grades = {5, 2, 5, 3, 5, 4, 2, 3, 1, 1, 3, 0, 5};
        int[] count = new int[6];

        // for-each loop to count the frequency of each grade
        for (int grade : grades) {
            count[grade]++;
        }

        // iterate over the count array to print the frequency of each grade
        for (int i = 0; i < count.length; i++) {
            System.out.printf("%d - %.2f%%\n", i, (double) count[i] / grades.length * 100);
        }
    }
}