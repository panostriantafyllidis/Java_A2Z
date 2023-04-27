package gr.aueb.elearn.ch4;

/**
 *
 * Will calculate the sum and the product of the first 10 numbers
 */
public class ForSumMul {

    public static void main(String[] args) {
        int sum=0;
        int mul=1;

        for (int i=1; i <=10; i++) {
            sum= sum + i;
        }

        for (int i=1; i <=10; i++) {
            mul = mul * i;
        }

        System.out.println("Sum and Mul of the 10 first numbers");
        System.out.printf("Sum: %d\tMul: %,d", sum , mul);

    }
}
