package gr.aueb.elearn.ch5;

/**
 * Shows the values of two Dice in a scale of 1-6
 */

public class Dice {
    public static void main(String[] args) {
        int dice1, dice2;

        //Math.random() returns a value "double"
        //assuming r , in the span of 0.0 <= r < 6.0
        for (int i=1 ; i<=5  ; i++){
            dice1=(int) (Math.random() * 6 + 1);
            dice2=(int) (Math.random() * 6 + 1);

            System.out.println(dice1+","+dice2);

        }
    }
}
