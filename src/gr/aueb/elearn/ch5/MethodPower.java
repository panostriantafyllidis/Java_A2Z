package gr.aueb.elearn.ch5;

import java.util.Scanner;

/**
 * Sets a method that calculates the a^n
 */
public class MethodPower {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int power, a,n;
        System.out.println("Provide two integers");
        a = in.nextInt();
        n = in.nextInt();

        power= pow(a,n);
        System.out.printf("%d with power of %d is: %d", a, n,power);
    }

    public static int pow(int a, int n) {
        int power = 1;
        for (int i = 1; i <= n; i++) {
            power = power * a;
        }
        return power;
    }
}
