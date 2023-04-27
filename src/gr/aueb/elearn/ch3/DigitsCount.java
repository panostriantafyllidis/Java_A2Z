package gr.aueb.elearn.ch3;

import java.util.Scanner;

/**
*It calculates the amount of digits of an integer.
* eg. 100 (3) , 35 (2) , 5678 (4) etc etc
*
 */

public class DigitsCount {

public static void main(String[] args) {
//Assigning values to variables
Scanner in = new Scanner(System.in);
int num,count =0 ;
int result;

System.out.println("Provide an integer number");
num = in.nextInt();

result = num;

//do...while
do{

result=result/10;
count ++;

} while (result != 0);



//Print results
System.out.printf("The total digits of %d is %d", num , count);


in.close();
    }
}