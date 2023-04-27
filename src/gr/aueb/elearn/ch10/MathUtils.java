package gr.aueb.elearn.ch10;

/**
 * Provides mathematical functions of summary,
 * subtraction, multiplication and division
 */
public class MathUtils {
    //... <- to add multiple numbers from the main, but they all need to be same type aka Ints
    public static int add(int...numbers) {
        int result =0;

        // For each number "num" of number list "numbers"
        for (int num: numbers){
            result+=num;
        }

        return result;

    }

    public static int sub(int a, int b) {
        return a-b;

    }

    public static int div(int a, int b) {
        if (b!=0) {
            return a / b;
        }else{
            System.out.println("Cant divide with 0");
            return 0;
        }
    }

    public static int mul(int a, int b) {
        return a*b;

    }




}
