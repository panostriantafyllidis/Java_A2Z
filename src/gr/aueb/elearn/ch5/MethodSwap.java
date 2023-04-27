package gr.aueb.elearn.ch5;

/**
 * Swap Demo that shows the swap and the transition of the parameters by value.
 */
public class MethodSwap {
    public static void main(String[] args) {
        int x =15, y=1;

        swap(x,y);

        System.out.printf("x=%d , y=%d", x, y);
    }

    public static void swap (int x, int y){
        int temp = x;
        x =y;
        y=temp;

    }
}
