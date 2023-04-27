package gr.aueb.elearn.ch2;

public class ExpressionsDemon {

    public static void main(String[] args) {

        /*
         * +, -, *, % , / , ++ , --
         */

        int sum = 5+4;
        int a=4;
        int result=0;
        int i = 153;
        long sumLong=0;

        sum= (5+4)*12;
        sum= (((5+4)*10)- ((2+8)%3));
        sum= 4/3;

        // sum= 4 / 0 ;
        // NEVER divide by 0 . ERROR.

        result = a++;  //result -> 4 , a -> 5
        result = ++a;  // a->6 , result -> 6

        result = result + 5; // result-> 11
        result += 5 ;

        int decades = i/100; // i-> 1
        int monades = 1 % 100; // i-> 53

        sumLong = sum;
        sum = (int) sumLong;

        sumLong = (a * i);


    }
}
